def upper_case(text):
    lower = 'abcdefghijklmnopqrstuvwxyz'
    upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
    converted = ""
    for characters in text:
        if characters in lower:
            Character_index = lower.index(characters)
            converted = converted + upper[Character_index]
        else:
            converted = converted + characters
    return converted
    
 

print(upper_case(text="the lord is good"))
