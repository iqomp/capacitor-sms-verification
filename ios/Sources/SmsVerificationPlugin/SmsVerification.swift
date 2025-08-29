import Foundation

@objc public class SmsVerification: NSObject {
    @objc public func echo(_ value: String) -> String {
        print(value)
        return value
    }
}
