# `equals` and `hashCode` in Java

## 1) What is the rule (or contract) between `equals` and `hashCode`?

* If two objects are equal with `equals`, they must give the same `hashCode` number.

* If two objects are not equal, they do not need different `hashCode` numbers. However, different numbers can make your program faster.

## 2) Why should you change `hashCode` whenever you change `equals`?

* Collections like `HashMap` and `HashSet` use `hashCode` first to pick a group (called a bucket). Then they use `equals` to check if two items are really the same.

* If you forget `hashCode`, equal items can go into different groups. Then your program might save two copies of the same item or fail to find it.

## 3) How `HashSet` and `HashMap` use them

### `HashSet` (no duplicate elements)

* First, it checks `hashCode()` to find the right bucket quickly.

* Inside that bucket, it checks `equals()` against existing items.

* Only when `equals()` says two items are equal does `HashSet` treat the new item as a duplicate and skip adding it.

* Remember: two different items can have the same `hashCode()` (a collision), so `hashCode()` alone cannot prove an item is a duplicate.

### `HashMap` (no duplicate keys)

* It uses `hashCode()` on the key to find the right bucket fast, then uses `equals()` on the key to check if that key already exists.

* If the key is already there (`equals()` is `true`), `HashMap` replaces the old value with the new value instead of adding a second entry with the same key. (Values themselves can repeat.)