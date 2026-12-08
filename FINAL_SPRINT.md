# Warehouse Inventory & Order Priority System

## Demo Video

[Link to demo video](https://drive.google.com/file/d/1NtKMmFBoN9J6d-UNgB5aWmbD6WwOP0A_/view?usp=sharing)

## Binary Search Tree

### 1. Why does in-order traversal return a BST's priorities in sorted order?

In order traversal returns priorities in ascending order because it goes through the left branch first, adds the current node (parent), then goes through the right branch. In my BST, lower priorities go to the left and higher or equal priorities go to the right. The same pattern is repeated at every node, which results in the priorities being sorted in order.

### 2. What happens when you insert 1, 2, 3, 4, and 5 in that order? How does it affect performance?

If you insert 1, 2, 3, 4 and 5 in that order, it would result in a BST that resembles a diagonal line that forms a chain of right children (\). Inserting 1 first would make that the root node, then 2 would be placed to the right because it's larger than 1, and so on. Finding the highest priority means following the chain all the way to the last node. As the tree grows, there’s one more node to check for every order added to the chain.

### 3. How do average-case and worst-case time complexity differ for a BST?

Average case time complexity is a scenario where nodes are spread across the left and right branches, so a search can rule out a large part of the tree at each step. Usually, that means only having to check a smaller fraction of the nodes in the tree.

Worst case time complexity is a scenario where the BST can form a long chain of nodes, like when the values in question 2 are inserted in sorted order. Searching for a value at the far end of the chain can mean checking every node from the root down.

### 4. Where does your tree put duplicate priorities, and why?

My BST puts higher or equal priority orders to the right. So, when an order has the same priority level as the current node, it's placed in the right branch. This gives me a consistent rule for handling a priority level "tie" and lets me keep both orders in the tree.

## Sorting Algorithm

### 5. How does insertion sort work? Walk through a small example.

Insertion sort works by building a sorted part of the list one element at a time. It starts with the first element, which is already sorted on it's own. Then it holds the next element in a variable and shifts larger elements to the right until it finds the correct spot. 

For example, say you want to sort products with the following prices `[4.99, 2.99, 3.99]` using my `sortProductsByPrice()` method:

- **First Pass**: The method holds the product priced at `2.99` in a variable and compares it with `4.99`. Since `4.99` is greater, I shift it one spot to the right. The list temporarily looks like `[4.99, 4.99, 3.99]`, and the inner loop's index moves to `-1`. That means it's reached the beginning, so I place the held product at index `0`. The list is now `[2.99, 4.99, 3.99]`.
- **Second Pass**: The method holds the product priced at `3.99` and compares it with `4.99`, which shifts one spot to the right again. Then it compares `3.99` with `2.99`. Since `2.99` is smaller, it stays where it is. It places the held product between them, so the final list is `[2.99, 3.99, 4.99]`.

### 6. What is the time complexity of insertion sort?

If the products are already sorted, each product after the first gets compared with the one to its left, and nothing needs to shift. If the products are in reverse order, each product has to move past all the products before it. A list twice as long takes about twice as much work in the first case and about four times as much in the second.

### 7. When does insertion sort perform well?

Insertion sort performs well when the list is small or nearly sorted. In the case of a small list, there are not many items to work through. In a nearly sorted list, most items would already be close to where they need to be in those cases, so the inner loop would only need to shift a few items.

### 8. How suitable is insertion sort for very large datasets, and why?

Insertion sort is generally a poor fit for a very large, unsorted list. To build on my answer to question 7, if a large list is out of order each element may have to shift past many other elements, so the work would add up quickly. If the list was already closer to being sorted, the work could still be fast because there would be fewer shifts needed.

## System Design

### 9. Why might you sort data in the application instead of in the database?

Sorting data in the application instead of in the database can be useful if the data is already stored in memory, and you want a different order without having to make another database query.

### 10. What is one advantage of using a BST in this system?

An advantage of using a BST in this system would be being able to create a method such as `findHighest()`. Since the tree keeps orders positioned by priority as they're inserted, the warehouse system can follow the right order nodes to the highest priority order without sorting the list again, which makes it simple to figure out which order to handle first.

### 11. What is one limitation of your current design?

The biggest limitation of my current design for the warehouse system would be that my priority tree lives in memory, so it starts empty every time the application restarts. The orders are still saved in the database and easily accessible through the `GET /orders` route, but the priority endpoints only see orders added during the current run.

## AI Usage

### Insertion sort - around December 6

I asked ChatGPT for help with visualizing how shifting would work in a block of code, and to provide me with some examples so I could implement it myself. Once I had the right idea, I wrote the `sortProductsByPrice()`, and `sortProductsByStock()` helper methods, and the `sortProducts()` method to determine which helper method to use based on the `sortValue`.

### Binary search tree - around December 7

I used ChatGPT here as well for help with clarifying what the recursive insertion method returns and how the traversal calls share one list. Once I understood how I needed to tackle this a bit better, it was fairly straight forward to implement while fixing the given code.