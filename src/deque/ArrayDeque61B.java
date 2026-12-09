package deque;

import java.sql.Array;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.lang.Math;
import java.util.Iterator;

public class ArrayDeque61B<T> implements Deque61B<T>, Iterable<T> {
    private int head;
    private int tail;
    private float RFACTOR=2;
    private int tot_size=8;
    private int size;
    private T[] items=(T[]) new Object[tot_size];

    public ArrayDeque61B(){
        head=0;
        tail=0;
        size=0;
    }

    private void resize(int new_size){
        T[] newItems=(T[]) new Object[new_size];
        int tmp=(head>tail?tail+tot_size:tail);
        for(int i=head;i!=tmp;i++)
            newItems[i-head]=items[i%tot_size];
        tail=tmp-head;
        head=0;
        items=newItems;
        tot_size=new_size;
    }

    private void resize(){
        resize((int)(tot_size*RFACTOR));
    }

    private void shrink(){
        if(size*4>tot_size||tot_size<16)
            return;
        int new_size=tot_size;
        while(new_size>RFACTOR*size&&new_size>=16*RFACTOR)
            new_size=(int)(new_size/RFACTOR);
        resize(new_size);
    }

    @Override
    public void addFirst(T x) {
        if(size==tot_size-1)
            resize();
        head=Math.floorMod(head-1,tot_size);
        items[head]=x;
        size++;
    }

    @Override
    public void addLast(T x) {
        if(size==tot_size-1)
            resize();
        items[tail]=x;
        tail=(tail+1)%tot_size;
        size++;
    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        for(int i=head;i!=tail;i=(i+1)%tot_size)
            returnList.add(items[i]);
        return returnList;
    }

    @Override
    public boolean isEmpty() {
        return size==0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        if(size==0)
            return null;
        T ret=items[head];
        head=(head+1)%tot_size;
        size--;
        shrink();
        return ret;
    }

    @Override
    public T removeLast() {
        if(size==0)
            return null;
        tail=Math.floorMod(tail-1,tot_size);
        T ret=items[tail];
        size--;
        shrink();
        return ret;
    }

    @Override
    public T get(int index) {
        if(index>=size||index<0)
            return null;
        return items[(head+index)%tot_size];
    }

    @Override
    public T getRecursive(int index) {
        throw new UnsupportedOperationException("No need to implement getRecursive for proj 1b");
    }

    private class MyIterator implements Iterator<T>{
        int i;
        public MyIterator(){
            i=head;
        }
        public boolean hasNext(){
            return i!=tail;
        }
        public T next(){
            T ret=items[i];
            i=(i+1)%tot_size;
            return ret;
        }
    }

    public int totSize(){
        return tot_size;
    }

    @Override
    public Iterator<T> iterator(){
        return new MyIterator();
    }

    @Override
    public boolean equals(Object other){
        if(this==other)
            return true;
        if(other==null)
            return false;
        if(other.getClass()!=this.getClass())
            return false;
        ArrayDeque61B o=(ArrayDeque61B) other;
        if(o.size()!=this.size())
            return false;
        int i=o.head,j=this.head;
        while(j!=this.tail){
            if(o.items[i]!=this.items[j])
                return false;
            i=(i+1)%o.tot_size;
            j=(j+1)%this.tot_size;
        }
        return true;
    }

    @Override
    public String toString(){
        List<String> ret=new ArrayList<>();
        for(T x:this)
            ret.add(x.toString());
        return String.join(", ",ret);
    }
}
