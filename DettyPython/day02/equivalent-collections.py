#write a function tat takes a collection of numbers and return the equivalent collection that contains True for all positions where there are even numbers and false in a positions where there are odd numbers 

def equivalent_collections(numbers):
	collection = []
	for counter in numbers :
		if counter %2 ==0:
			 collection.append("true")
	
		else:
			 collection.append("false")
	return collection;
			
print(equivalent_collections([2,2,4,5,6,6]))

	
