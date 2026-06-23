/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package adt;

/**
 *
 * @author loyyi
 */
public interface SortedListInterface<T extends Comparable<T>> extends Iterable<T> {

    public boolean add(T newEntry);

    public boolean remove(T Entry);

    public void clear();

    public SortedListInterface<T> search(T data);

    public boolean List();

    public boolean isEmpty();

    public boolean amend(T oldEntry, T newEntry);//mean edit

    public boolean merge(T existData, T newData);

    public T get(int index);
     
    public int size();

}
