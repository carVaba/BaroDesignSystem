import SwiftUI

#if canImport(UIKit)
import UIKit
#elseif canImport(AppKit)
import AppKit
#endif

enum DS {
    enum Space {
        static let s1: CGFloat = 4
        static let s2: CGFloat = 8
        static let s3: CGFloat = 12
        static let s4: CGFloat = 16
        static let cardPadding: CGFloat = 18
        static let s5: CGFloat = 20
        static let s6: CGFloat = 24
        static let s8: CGFloat = 32
        static let s12: CGFloat = 48
    }

    enum Radius {
        static let xs: CGFloat = 6
        static let sm: CGFloat = 8
        static let control: CGFloat = 10
        static let md: CGFloat = 12
        static let lg: CGFloat = 16
        static let pill: CGFloat = 999
    }

    enum TouchTarget {
        static let min: CGFloat = 44
    }

    enum Color {
        static let canvas = adaptive(light: 0xF2F2F7, dark: 0x000000)
        static let surface = adaptive(light: 0xFFFFFF, dark: 0x1C1C1E)
        static let subtle = adaptive(light: 0xF2F2F7, dark: 0x2C2C2E)
        static let tintInfo = adaptive(light: 0xEEF4FF, dark: 0x14253C)
        static let border = adaptive(light: 0xE5E5EA, dark: 0x38383A)
        static let borderTintInfo = adaptive(light: 0xC3DBFF, dark: 0x27507F)
        static let textPrimary = adaptive(light: 0x1D1D1F, dark: 0xF5F5F7)
        static let textMuted = adaptive(light: 0x6E6E73, dark: 0x98989D)
        static let textOnSolid = SwiftUI.Color.white
        static let accent = adaptive(light: 0x007AFF, dark: 0x0A84FF)
        static let positive = adaptive(light: 0x34C759, dark: 0x32D74B)
        static let warning = adaptive(light: 0xFF9F0A, dark: 0xFF9F0A)
        static let negative = adaptive(light: 0xFF3B30, dark: 0xFF453A)

        static let chartSeries: [SwiftUI.Color] = [
            hex(0x0071E3), hex(0x34C759), hex(0xFF9F0A), hex(0xFF453A),
            hex(0xAF52DE), hex(0x5AC8FA), hex(0xFFD60A), hex(0xFF375F),
            hex(0x64D2FF), hex(0x30D158), hex(0xBF5AF2), hex(0x8E8E93),
        ]

        static func hex(_ value: UInt32) -> SwiftUI.Color {
            let r = Double((value >> 16) & 0xFF) / 255
            let g = Double((value >> 8) & 0xFF) / 255
            let b = Double(value & 0xFF) / 255
            return SwiftUI.Color(red: r, green: g, blue: b)
        }

        static func adaptive(light: UInt32, dark: UInt32) -> SwiftUI.Color {
            #if canImport(UIKit)
            return SwiftUI.Color(UIColor { traits in
                let hex = traits.userInterfaceStyle == .dark ? dark : light
                return UIColor(
                    red: CGFloat((hex >> 16) & 0xFF) / 255,
                    green: CGFloat((hex >> 8) & 0xFF) / 255,
                    blue: CGFloat(hex & 0xFF) / 255,
                    alpha: 1
                )
            })
            #elseif canImport(AppKit)
            return SwiftUI.Color(NSColor(name: nil) { appearance in
                let isDark = appearance.bestMatch(from: [.darkAqua, .aqua]) == .darkAqua
                let hex = isDark ? dark : light
                return NSColor(
                    red: CGFloat((hex >> 16) & 0xFF) / 255,
                    green: CGFloat((hex >> 8) & 0xFF) / 255,
                    blue: CGFloat(hex & 0xFF) / 255,
                    alpha: 1
                )
            })
            #else
            return hex(light)
            #endif
        }
    }
}

enum DSStatus {
    case accent
    case positive
    case warning
    case negative

    var foreground: Color {
        switch self {
        case .accent: DS.Color.accent
        case .positive: DS.Color.positive
        case .warning: DS.Color.warning
        case .negative: DS.Color.negative
        }
    }

    var softBackground: Color {
        foreground.opacity(0.14)
    }

    static func forProgress(_ ratio: Double) -> DSStatus {
        if ratio >= 1.0 { return .negative }
        if ratio >= 0.8 { return .warning }
        return .positive
    }
}

struct DSCard<Content: View>: View {
    private let content: Content

    init(@ViewBuilder content: () -> Content) {
        self.content = content()
    }

    var body: some View {
        content
            .padding(DS.Space.cardPadding)
            .frame(maxWidth: .infinity, alignment: .leading)
            .background(DS.Color.surface)
            .clipShape(RoundedRectangle(cornerRadius: DS.Radius.lg, style: .continuous))
            .overlay(
                RoundedRectangle(cornerRadius: DS.Radius.lg, style: .continuous)
                    .stroke(DS.Color.border, lineWidth: 1)
            )
    }
}

struct DSStatusCard<Content: View>: View {
    private let status: DSStatus
    private let content: Content

    init(status: DSStatus, @ViewBuilder content: () -> Content) {
        self.status = status
        self.content = content()
    }

    var body: some View {
        HStack(spacing: 0) {
            Rectangle()
                .fill(status.foreground)
                .frame(width: 4)
            content
                .padding(DS.Space.cardPadding)
                .frame(maxWidth: .infinity, alignment: .leading)
        }
        .background(DS.Color.surface)
        .clipShape(RoundedRectangle(cornerRadius: DS.Radius.lg, style: .continuous))
        .overlay(
            RoundedRectangle(cornerRadius: DS.Radius.lg, style: .continuous)
                .stroke(DS.Color.border, lineWidth: 1)
        )
    }
}

struct DSBadge: View {
    let text: String
    let status: DSStatus

    var body: some View {
        Text(text)
            .font(.system(size: 12, weight: .semibold))
            .foregroundStyle(status.foreground)
            .padding(.horizontal, 10)
            .padding(.vertical, 3)
            .background(status.softBackground)
            .clipShape(Capsule())
    }
}

struct DSProgressBar: View {
    let progress: Double
    let status: DSStatus

    var body: some View {
        let clamped = min(max(progress, 0), 1)
        GeometryReader { proxy in
            ZStack(alignment: .leading) {
                Capsule()
                    .fill(DS.Color.subtle)
                Capsule()
                    .fill(status.foreground)
                    .frame(width: proxy.size.width * clamped)
            }
        }
        .frame(height: 10)
    }
}

struct DSPrimaryButtonStyle: ButtonStyle {
    let fillColor: Color

    init(fillColor: Color = DS.Color.accent) {
        self.fillColor = fillColor
    }

    func makeBody(configuration: Configuration) -> some View {
        configuration.label
            .font(.system(size: 15, weight: .semibold))
            .foregroundStyle(DS.Color.textOnSolid)
            .frame(minHeight: DS.TouchTarget.min)
            .padding(.horizontal, DS.Space.s4)
            .background(fillColor)
            .clipShape(RoundedRectangle(cornerRadius: DS.Radius.sm, style: .continuous))
            .opacity(configuration.isPressed ? 0.9 : 1)
            .scaleEffect(configuration.isPressed ? 0.97 : 1)
            .animation(.easeOut(duration: 0.15), value: configuration.isPressed)
    }
}
