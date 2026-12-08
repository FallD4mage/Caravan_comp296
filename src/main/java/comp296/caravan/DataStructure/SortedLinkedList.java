package comp296.caravan.DataStructure;

import java.util.AbstractSequentialList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.ListIterator;

public class SortedLinkedList<T> extends AbstractSequentialList<T> {
    private  final LinkedList<T> list = new LinkedList<>();
    private final Comparator<? super T> comparator; //?

    public SortedLinkedList() {
        this.comparator = null;
    }
    public SortedLinkedList(Comparator<? super T> comparator) {
        this.comparator = comparator;
    }
    @Override public boolean add(T element) {
        ListIterator<T> iterator = list.listIterator();
        while(iterator.hasNext()) {
            T current = iterator.next();
            if(compare(element, current) < 0) {
                iterator.previous();
                iterator.add(element);
                return true;
            }
        }
        iterator.add(element);
        return true;
    }
    @Override public ListIterator<T> listIterator(int index) {
        return list.listIterator(index);
    }
    @Override public int size() {
        return list.size();
    }
    @SuppressWarnings ("unchecked")
    public int compare(T o1, T o2) {
        if(comparator != null) {
            return comparator.compare(o1, o2);
        } else {
            return ((Comparable<? super T>) o1).compareTo(o2); //?
        }
    }
}