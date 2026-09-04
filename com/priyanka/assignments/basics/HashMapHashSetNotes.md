# HashMap and HashSet - Interview Notes

## HashMap

HashMap stores data as key-value pairs.

Example:

Key -> Value

1 -> 2
2 -> 5
3 -> 1

Keys must be unique, but values can be duplicated.

### Basic internal working

When we put or get a key:

hashCode()
    ↓
Find bucket
    ↓
equals()
    ↓
Find exact key
    ↓
Return value

### Hash Collision

Different keys can have the same hashCode and therefore end up in the same bucket.

hashCode() same
        ↓
Same bucket
        ↓
equals() distinguishes the keys

### equals() and hashCode() contract

If two objects are equal according to equals(),
they must have the same hashCode().

Same hashCode() does NOT mean that equals() must be true.

## HashSet

HashSet stores unique elements.

HashSet internally uses a HashMap.

The Set element is stored as the key in the underlying HashMap.

HashSet uses hashCode() and equals() to determine whether an equivalent element already exists.

Therefore duplicate elements are not added.

## When to use

HashSet:
- Need unique values
- Need fast existence/duplicate checking

HashMap:
- Need key-value mapping
- Need lookup by key
- Need frequency/count mapping

## Complexity

HashMap get/put:
O(1) average

HashSet add/contains:
O(1) average

Worst-case complexity can be different because of hash collisions.
