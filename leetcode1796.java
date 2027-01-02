public class Main {

    public static int secondHighest(String s) {

        int largest = -1;
        int second = -1;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {

                int digit = ch - '0';

                if (digit > largest) {
                    second = largest;
                    largest = digit;
                }
                else if (digit < largest && digit > second) {
                    second = digit;
                }
            }
        }

        return second;
    }

    public static void main(String[] args) {

        System.out.println(secondHighest("dfa12321afd"));
        System.out.println(secondHighest("abc1111"));
        System.out.println(secondHighest("99999"));
        System.out.println(secondHighest("123456789"));
    }
}

/*
============================================================
LEETCODE 1796: SECOND LARGEST DIGIT IN A STRING
============================================================

PROBLEM UNDERSTANDING:

We are given a string containing lowercase English letters
and numerical digits.

Our task is to find the SECOND LARGEST DISTINCT DIGIT
present in the string.

If a second largest distinct digit does not exist,
we must return -1.

IMPORTANT:
We need the second largest DISTINCT digit, not the
second most frequently occurring digit.

Example:
s = "dfa12321afd"

Distinct digits = 1, 2, 3

Largest digit = 3
Second largest digit = 2

Answer = 2


------------------------------------------------------------
APPROACH 1: BRUTE FORCE (HASHSET + SORTING)
------------------------------------------------------------

INTUITION:

First collect all unique digits from the string.

A HashSet is useful because it automatically removes
duplicate digits.

After collecting the digits:
1. Convert the set into a list.
2. Sort the list in descending order.
3. If at least two distinct digits exist, return the
   second element.
4. Otherwise, return -1.

WHY IS THIS NOT THE MOST OPTIMAL APPROACH?

Sorting is unnecessary here because we only have
10 possible digits, from 0 to 9.

We can find the second largest digit in a single traversal
without using any extra data structure.

Time Complexity: O(n)
Space Complexity: O(1) because at most 10 digits exist.


------------------------------------------------------------
APPROACH 2: OPTIMAL (ONE-PASS GREEDY)
------------------------------------------------------------

CORE INTUITION:

We do not need to store all the digits or sort them.

Instead, we only need to remember two values:

1. largest:
   Stores the largest distinct digit found so far.

2. second:
   Stores the second largest distinct digit found so far.

Initially, both variables are -1 because all valid digits
are between 0 and 9.

As we traverse the string, we update these two variables
whenever we find a better candidate.


STEP-BY-STEP ALGORITHM:

STEP 1:
Initialize two variables:

largest = -1
second = -1

STEP 2:
Traverse the string character by character.

STEP 3:
Check whether the current character is a digit.

If it is a letter, ignore it.

STEP 4:
Convert the digit character into an integer.

Example:
'5' - '0' = 5

STEP 5:
Compare the current digit with largest.

CASE 1: Current digit is greater than largest.

This means we have found a new largest digit.

The previous largest digit now becomes the second largest.

Update:

second = largest
largest = digit

CASE 2: Current digit is smaller than largest but
        greater than second.

This means the current digit is a better candidate
for the second largest position.

Update:

second = digit

CASE 3: Current digit is equal to largest or smaller
        than or equal to second.

Do nothing because it cannot improve our answer.

STEP 6:
After processing the complete string, return second.

If a second distinct digit does not exist,
second will still be -1.


------------------------------------------------------------
DRY RUN:
------------------------------------------------------------

Input:
s = "dfa12321afd"

Initially:

largest = -1
second = -1

1. Character = 'd'
   It is a letter, so ignore it.

2. Character = 'f'
   It is a letter, so ignore it.

3. Character = 'a'
   It is a letter, so ignore it.

4. Character = '1'
   digit = 1

   1 > largest (-1)

   second = -1
   largest = 1

5. Character = '2'
   digit = 2

   2 > largest (1)

   second = 1
   largest = 2

6. Character = '3'
   digit = 3

   3 > largest (2)

   second = 2
   largest = 3

7. Character = '2'
   digit = 2

   2 is smaller than largest (3)
   2 is equal to second (2)

   No update.

8. Character = '1'
   digit = 1

   1 is smaller than second (2)

   No update.

9. Remaining characters are letters.
   Ignore them.

FINAL VALUES:

largest = 3
second = 2

RETURN 2


------------------------------------------------------------
WHY DOES THIS APPROACH WORK?
------------------------------------------------------------

At every step, we maintain the two largest DISTINCT
digits encountered so far.

Whenever we find a digit greater than the current largest,
the old largest automatically becomes the second largest.

Whenever we find a digit between largest and second,
we update second.

We also ignore duplicate occurrences of the largest digit
because the second largest must be DISTINCT.

Since every character is processed, the final second
variable contains the correct answer.

If there is only one distinct digit or no digit,
second remains -1.


------------------------------------------------------------
IMPORTANT EDGE CASES:
------------------------------------------------------------

CASE 1:
s = "99999"

Only one distinct digit exists.

Answer = -1

CASE 2:
s = "abc"

There are no numerical digits.

Answer = -1

CASE 3:
s = "123456789"

Largest = 9
Second largest = 8

Answer = 8

CASE 4:
s = "111234"

Distinct digits = 1, 2, 3, 4

Second largest = 3

Answer = 3


------------------------------------------------------------
COMPLEXITY ANALYSIS:
------------------------------------------------------------

TIME COMPLEXITY: O(n)

We traverse the string exactly once.

Each character requires only constant-time comparisons
and updates.

SPACE COMPLEXITY: O(1)

We use only two integer variables:
largest and second.

We do not use a HashSet, HashMap, sorting, or any
other additional data structure.


------------------------------------------------------------
IMPORTANT TAKEAWAY:
------------------------------------------------------------

Whenever a problem asks for the largest and second
largest DISTINCT values, consider maintaining two
variables instead of sorting the entire collection.

Remember these two conditions:

1. If current > largest:
      second = largest
      largest = current

2. Else if current < largest AND current > second:
      second = current

The first condition handles a new maximum.
The second condition handles a new second maximum.

PATTERN:
One-Pass Traversal + Greedy + Maintaining Top Two Values

============================================================
*/
