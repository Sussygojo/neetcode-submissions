class Solution:
    def isPalindrome(self, s: str) -> bool:
        result = re.sub(r'[^a-zA-Z0-9]', '', s).lower()
        reversed_text = result[::-1]
        if result == reversed_text :
            return True
        else:
            return False
        
        