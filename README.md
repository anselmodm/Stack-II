Stack II

For the resolution of this exercise, consider practical activity 7 of topic 6, which defines the behavior of a stack.

Based on this exercise:

▪ Create a StackFullException class that inherits from Exception and represents the exception that is produced 
when trying to insert a value into a stack that is already full.

▪ Create a StackEmptyException class that inherits from Exception and represents the exception that occurs 
when trying to obtain a value from a stack that is empty.

▪ Modify the push and pop methods of the Stack class so that they now throw StackFullException 
and StackEmptyException exceptions.
