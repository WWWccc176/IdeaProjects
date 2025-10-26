/**
 //Add
 boolean .add(E element):  将指定的元素添加到列表的末尾
 add(int index, E element): 将指定的元素插入到列表的指定位置。索引从 0 开始。如果索引超出范围 (index < 0 或 index > size())，会抛出 IndexOutOfBoundsException。
 addAll(Collection<? extends E> c): 将指定集合中的所有元素添加到列表的末尾，按照指定集合的迭代器返回元素的顺序添加。
 addAll(int index, Collection<? extends E> c): 将指定集合中的所有元素插入到列表的指定位置，从指定的位置开始插入。

//Remove（与add方法相似）
 remove(int index): 移除列表中指定位置的元素。并返回被移除的元素。索引从 0 开始。如果索引超出范围，会抛出 IndexOutOfBoundsException。
 remove(Object o): 移除列表中首次出现的指定元素（如果存在）
 removeAll(Collection<?> c): 移除列表中所有也包含在指定集合中的元素。
 void clear(): 从列表中移除所有元素。调用此方法后，列表将为空。
 get(int index): 返回列表中指定位置的元素。索引从 0 开始。如果索引超出范围，会抛出 IndexOutOfBoundsException。
 set(int index, E element): 用指定的元素替换列表中指定位置的元素。
 indexOf(Object o): 返回列表中首次出现的指定元素的索引，如果列表不包含此元素，则返回 -1。
 lastIndexOf(Object o): 返回列表中最后一次出现的指定元素的索引，如果列表不包含此元素，则返回 -1。
 size(): 返回列表中的元素数。
isEmpty(): 如果列表不包含元素，则返回 true。
contains(Object o): 如果列表包含指定的元素，则返回 true。
 Object[] toArray(): 返回一个包含列表中所有元素的数组，数组的元素顺序与列表的元素顺序相同。返回的数组是新的数组。
 List<E> subList(int fromIndex, int toIndex): 返回列表中指定的 fromIndex（包括）和 toIndex（不包括）之间的部分视图。



 * */