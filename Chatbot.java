import java.util.HashMap;
import java.util.Scanner;

public class Chatbot{
	public static void main(String[] args){

	Scanner scanner = new Scanner(System.in);
	HashMap<String, String>responses = new HashMap<>();

	responses.put("hi", "Hi i am movie bot help");
	responses.put("genre", "type a genre like thriller, horror, romantic");
	responses.put("thriller", "Movies like: Fast and Furious, Godzilla.");
	responses.put("horror", "Scary movie 4, incidious");
	responses.put("romantic", "la la land , The Drama");
	responses.put("bye", "Thankyou for using Moviebot!");

	System.out.println("Moviebot: Hi Tell me your Genre (type bye for exit)");

	while(true){
		System.out.println("You:");
		String userInput = scanner.nextLine().toLowerCase();

		if(userInput.equals("bye")){
			System.out.println("Moviebot:" + responses.get("bye"));
			break;
		}

		boolean responsesfound = false;

		for (String key : responses.keySet()){
			if(userInput.contains(key)){
				System.out.println("Moviebot:" + responses.get(key));
				responsesfound = true;
				break;
			}
		}

		if(!responsesfound){
			System.out.println("Moviebot: hmm Tell me genre like thriller, romantic or horror");
		}

	}

	scanner.close();
	}
}
/*# Chatbot Program Using HashMap in Java

The given Java program implements a simple **Movie Recommendation Chatbot** using a `HashMap`. The chatbot interacts with the user through the console and suggests movie names based on the genre entered by the user.

The chatbot supports genres such as:

* Thriller
* Horror
* Romantic

The program continues running until the user types:

```text id="yqr5cy"
bye
```

---

# Concept of Chatbot

A chatbot is a software application that communicates with users through text or voice. This chatbot is a **rule-based chatbot**, meaning it replies based on predefined responses stored in a `HashMap`.

The chatbot:

1. Takes user input
2. Searches for matching keywords
3. Displays predefined responses

---

# Concept of HashMap

A `HashMap` in Java stores data in:

* Key–Value pairs

Syntax:

```java id="trpjlwm"
HashMap<Key, Value>
```

Example:

```java id="cti81g"
responses.put("hi", "Hi i am movie bot help");
```

Here:

* `"hi"` → key
* `"Hi i am movie bot help"` → value

The chatbot searches for keys and prints corresponding values.

---

# Import Statements

```java id="d5n8ed"
import java.util.HashMap;
import java.util.Scanner;
```

### `HashMap`

Used to store chatbot responses.

### `Scanner`

Used to take user input from keyboard.

---

# Main Method

```java id="oz3drm"
public static void main(String[] args)
```

Execution of program starts from this method.

---

# Scanner Object

```java id="0r2km4"
Scanner scanner = new Scanner(System.in);
```

Used to read user input.

---

# Creating HashMap

```java id="11zv11"
HashMap<String, String> responses = new HashMap<>();
```

Stores chatbot keywords and responses.

---

# Adding Responses

```java id="l6v74j"
responses.put("thriller", "Movies like: Fast and Furious, Godzilla.");
```

This means:

* If user types `"thriller"`
* Bot replies with:
  `"Movies like: Fast and Furious, Godzilla."`

---

# Initial Greeting

```java id="8st52j"
System.out.println("Moviebot: Hi Tell me your Genre (type bye for exit)");
```

Displays welcome message.

---

# Infinite Loop

```java id="u7k3gp"
while(true)
```

The chatbot continuously interacts with the user until `"bye"` is entered.

---

# Taking User Input

```java id="msjz6g"
String userInput = scanner.nextLine().toLowerCase();
```

### `nextLine()`

Reads full user input.

### `toLowerCase()`

Converts input to lowercase to avoid case sensitivity.

Example:

```text id="jlwm5v"
HORROR → horror
```

---

# Exit Condition

```java id="jlwm6t"
if(userInput.equals("bye"))
```

If user types `"bye"`:

* Bot prints goodbye message
* Loop terminates using:

```java id="pkxjlwm"
break;
```

---

# Response Search

```java id="djlwm0"
for (String key : responses.keySet())
```

The loop checks every keyword stored in the HashMap.

---

# Matching User Input

```java id="tmfjlwm"
if(userInput.contains(key))
```

If input contains a keyword:

* Bot prints corresponding response.

Example:

```text id="jlwmzt"
Input: thriller
```

Bot Output:

```text id="g7mjlwm"
Movies like: Fast and Furious, Godzilla.
```

---

# Response Found Variable

```java id="2udtjlwm"
boolean responsesfound = false;
```

Tracks whether a matching response was found.

If a match occurs:

```java id="jlwmj4"
responsesfound = true;
```

---

# Default Response

If no keyword matches:

```java id="6vjlwm"
if(!responsesfound)
```

Bot prints:

```text id="jlwmq4"
Moviebot: hmm Tell me genre like thriller, romantic or horror
```

---

# Closing Scanner

```java id="0ljlwm"
scanner.close();
```

Releases memory resources after program ends.

---

# Dry Run of Program

---

# Step 1: Program Starts

Output:

```text id="jlwmow"
Moviebot: Hi Tell me your Genre (type bye for exit)
```

---

# Step 2: User Enters "hi"

Input:

```text id="e9jlwm"
hi
```

The program checks HashMap:

* `"hi"` exists

Bot Output:

```text id="rjjlwm"
Moviebot: Hi i am movie bot help
```

---

# Step 3: User Enters "genre"

Input:

```text id="l0jlwm"
genre
```

Bot finds key `"genre"`.

Output:

```text id="4xjlwm"
Moviebot: type a genre like thriller, horror, romantic
```

---

# Step 4: User Enters "thriller"

Input:

```text id="jlwmnf"
thriller
```

Bot Output:

```text id="6vjlwm"
Moviebot: Movies like: Fast and Furious, Godzilla.
```

---

# Step 5: User Enters Unknown Input

Input:

```text id="jlwm4x"
comedy
```

No matching keyword found.

Output:

```text id="0djlwm"
Moviebot: hmm Tell me genre like thriller, romantic or horror
```

---

# Step 6: User Enters "bye"

Input:

```text id="jlwmo7"
bye
```

Bot Output:

```text id="jlwm6m"
Moviebot: Thankyou for using Moviebot!
```

Program terminates.

---

# Sample Output

```text id="jlwm1x"
Moviebot: Hi Tell me your Genre (type bye for exit)

You:
hi
Moviebot: Hi i am movie bot help

You:
thriller
Moviebot: Movies like: Fast and Furious, Godzilla.

You:
romantic
Moviebot: la la land , The Drama

You:
bye
Moviebot: Thankyou for using Moviebot!
```

---

# Time Complexity

The chatbot searches all keys in the HashMap using a loop.

If there are `n` responses:

Time\ Complexity=O(n)

Where:

* `n` = number of chatbot keywords

---

# Space Complexity

The program stores responses in a HashMap.

If there are `n` responses:

Space\ Complexity=O(n)

---

# Advantages of This Chatbot

1. Simple and easy to understand
2. Fast response generation
3. Uses HashMap for efficient storage
4. Case-insensitive input handling
5. Interactive console communication

---

# Limitations

1. Only supports predefined responses
2. Cannot understand complex sentences
3. No AI or machine learning
4. Limited conversation capability

---

# Applications of Chatbots

* Customer support
* Movie recommendation systems
* Banking assistants
* Educational bots
* Online shopping support

---

# Conclusion

The given Java program successfully implements a simple rule-based movie recommendation chatbot using `HashMap` and `Scanner`. The chatbot takes user input, matches keywords with predefined responses, and displays appropriate movie recommendations. The program continues interacting until the user enters `"bye"`.
