def array_length(words):
	collection =[]
	
	for letters in words:
		if len(letters) > 1:
			collection.append (len(letters))
	return collection
print (array_length(["Uzor","James", "Udeh"]))	
