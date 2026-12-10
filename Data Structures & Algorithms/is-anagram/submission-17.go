func isAnagram(s string, t string) bool {
	if len(s) != len(t) {
		return false;
	}

	letterCounter := make(map[rune]int)

	for _, char := range s {
		letterCounter[char]++
	}
	
	for _, char := range t {
		letterCounter[char]--
	}

	for _, value := range letterCounter {
		if value != 0 {
			return false
		}
	}

	return true
	
}
