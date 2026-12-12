class Solution:
    def validIPAddress(self, queryIP: str) -> str:
        if "." in queryIP:
            parts = queryIP.split(".")
            if len(parts) != 4:
                return "Neither"
            for part in parts:
                if not part.isdigit() or not 0 <= int(part) <= 255:
                    return "Neither"
                if len(part) > 1 and part[0] == "0":
                    return "Neither"
            return "IPv4"
        
        if ":" in queryIP:
            parts = queryIP.split(":")
            if len(parts) != 8:
                return "Neither"
            hex_digits = set("0123456789abcdefABCDEF")
            for part in parts:
                if not (1 <= len(part) <= 4):
                    return "Neither"
                if not all(c in hex_digits for c in part):
                    return "Neither"
            return "IPv6"
        
        return "Neither"
