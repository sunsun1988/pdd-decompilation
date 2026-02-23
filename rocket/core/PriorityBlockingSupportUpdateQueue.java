package com.xunmeng.pinduoduo.rocket.core;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PriorityBlockingSupportUpdateQueue<E> extends AbstractQueue<E> implements Serializable, BlockingQueue<E> {
    private static final long serialVersionUID = 5595510919245408276L;
    private volatile transient int allocationSpinLock;
    private transient Comparator<? super E> comparator;
    private final ReentrantLock lock;
    private final Condition notEmpty;
    private PriorityQueue<E> q;
    private transient Object[] queue;
    private transient int size;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    final class a implements Iterator<E> {

        /* renamed from: a  reason: collision with root package name */
        final Object[] f19987a;
        int b;
        int c = -1;

        a(Object[] objArr) {
            this.f19987a = objArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < this.f19987a.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
            int i = this.b;
            Object[] objArr = this.f19987a;
            if (i < objArr.length) {
                this.c = i;
                this.b = i + 1;
                return (E) objArr[i];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            int i = this.c;
            if (i >= 0) {
                PriorityBlockingSupportUpdateQueue.this.removeEQ(this.f19987a[i]);
                this.c = -1;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public PriorityBlockingSupportUpdateQueue(int i) {
        this(i, null);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            objectInputStream.defaultReadObject();
            this.queue = new Object[this.q.size()];
            this.comparator = this.q.comparator();
            addAll(this.q);
        } finally {
            this.q = null;
        }
    }

    public PriorityBlockingSupportUpdateQueue() {
        this(11, null);
    }

    private E dequeue() {
        int i = this.size - 1;
        if (i < 0) {
            return null;
        }
        Object[] objArr = this.queue;
        E e = (E) objArr[0];
        Object obj = objArr[i];
        objArr[i] = null;
        Comparator<? super E> comparator = this.comparator;
        if (comparator == null) {
            siftDownComparable(0, obj, objArr, i);
        } else {
            siftDownUsingComparator(0, obj, objArr, i, comparator);
        }
        this.size = i;
        return e;
    }

    private void heapify() {
        Object[] objArr = this.queue;
        int i = this.size;
        int i2 = (i >>> 1) - 1;
        Comparator<? super E> comparator = this.comparator;
        if (comparator == null) {
            while (i2 >= 0) {
                siftDownComparable(i2, objArr[i2], objArr, i);
                i2--;
            }
            return;
        }
        while (i2 >= 0) {
            siftDownUsingComparator(i2, objArr[i2], objArr, i, comparator);
            i2--;
        }
    }

    private int indexOf(Object obj) {
        if (obj != null) {
            Object[] objArr = this.queue;
            int i = this.size;
            for (int i2 = 0; i2 < i; i2++) {
                if (obj.equals(objArr[i2])) {
                    return i2;
                }
            }
            return -1;
        }
        return -1;
    }

    private void removeAt(int i) {
        Object[] objArr = this.queue;
        int i2 = this.size - 1;
        if (i2 == i) {
            objArr[i] = null;
        } else {
            Object obj = objArr[i2];
            objArr[i2] = null;
            Comparator<? super E> comparator = this.comparator;
            if (comparator == null) {
                siftDownComparable(i, obj, objArr, i2);
            } else {
                siftDownUsingComparator(i, obj, objArr, i2, comparator);
            }
            if (objArr[i] == obj) {
                if (comparator == null) {
                    siftUpComparable(i, obj, objArr);
                } else {
                    siftUpUsingComparator(i, obj, objArr, comparator);
                }
            }
        }
        this.size = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Comparable] */
    private static <T> void siftDownComparable(int i, T t, Object[] objArr, int i2) {
        if (i2 > 0) {
            Comparable comparable = (Comparable) t;
            int i3 = i2 >>> 1;
            while (i < i3) {
                int i4 = (i << 1) + 1;
                ?? r2 = objArr[i4];
                int i5 = i4 + 1;
                T t2 = r2;
                if (i5 < i2) {
                    int compareTo = ((Comparable) r2).compareTo(objArr[i5]);
                    t2 = r2;
                    if (compareTo > 0) {
                        i4 = i5;
                        t2 = objArr[i5];
                    }
                }
                if (comparable.compareTo(t2) <= 0) {
                    break;
                }
                objArr[i] = t2;
                i = i4;
            }
            objArr[i] = comparable;
        }
    }

    private static <T> void siftDownUsingComparator(int i, T t, Object[] objArr, int i2, Comparator<? super T> comparator) {
        if (i2 > 0) {
            int i3 = i2 >>> 1;
            while (i < i3) {
                int i4 = (i << 1) + 1;
                Object obj = objArr[i4];
                int i5 = i4 + 1;
                if (i5 < i2 && comparator.compare(obj, objArr[i5]) > 0) {
                    obj = objArr[i5];
                    i4 = i5;
                }
                if (comparator.compare(t, obj) <= 0) {
                    break;
                }
                objArr[i] = obj;
                i = i4;
            }
            objArr[i] = t;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void siftUpComparable(int i, T t, Object[] objArr) {
        Comparable comparable = (Comparable) t;
        while (i > 0) {
            int i2 = (i - 1) >>> 1;
            Object[] objArr2 = objArr[i2];
            if (comparable.compareTo(objArr2) >= 0) {
                break;
            }
            objArr[i] = objArr2;
            i = i2;
        }
        objArr[i] = comparable;
    }

    private static <T> void siftUpUsingComparator(int i, T t, Object[] objArr, Comparator<? super T> comparator) {
        while (i > 0) {
            int i2 = (i - 1) >>> 1;
            Object obj = objArr[i2];
            if (comparator.compare(t, obj) >= 0) {
                break;
            }
            objArr[i] = obj;
            i = i2;
        }
        objArr[i] = t;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        this.lock.lock();
        try {
            PriorityQueue<E> priorityQueue = new PriorityQueue<>(Math.max(this.size, 1), this.comparator);
            this.q = priorityQueue;
            priorityQueue.addAll(this);
            objectOutputStream.defaultWriteObject();
        } finally {
            this.q = null;
            this.lock.unlock();
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] objArr = this.queue;
            int i = this.size;
            this.size = 0;
            for (int i2 = 0; i2 < i; i2++) {
                objArr[i2] = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean contains(Object obj) {
        boolean z;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (indexOf(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new a(toArray());
    }

    @Override // java.util.Queue
    public E peek() {
        E e;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.size == 0) {
                e = null;
            } else {
                e = (E) this.queue[0];
            }
            return e;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.Queue
    public E poll() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return dequeue();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean remove(Object obj) {
        boolean z;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int indexOf = indexOf(obj);
            if (indexOf == -1) {
                z = false;
            } else {
                removeAt(indexOf);
                z = true;
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
        removeAt(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void removeEQ(java.lang.Object r6) {
        /*
            r5 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r5.lock
            r0.lock()
            java.lang.Object[] r1 = r5.queue     // Catch: java.lang.Throwable -> L1b
            r2 = 0
            int r3 = r5.size     // Catch: java.lang.Throwable -> L1b
        La:
            if (r2 >= r3) goto L17
            r4 = r1[r2]     // Catch: java.lang.Throwable -> L1b
            if (r6 != r4) goto L14
            r5.removeAt(r2)     // Catch: java.lang.Throwable -> L1b
            goto L17
        L14:
            int r2 = r2 + 1
            goto La
        L17:
            r0.unlock()
            return
        L1b:
            r6 = move-exception
            r0.unlock()
            goto L21
        L20:
            throw r6
        L21:
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.rocket.core.PriorityBlockingSupportUpdateQueue.removeEQ(java.lang.Object):void");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.size;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lockInterruptibly();
        while (true) {
            try {
                E dequeue = dequeue();
                if (dequeue == null) {
                    this.notEmpty.await();
                } else {
                    return dequeue;
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return Arrays.copyOf(this.queue, this.size);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (tArr.length < i) {
                return (T[]) Arrays.copyOf(this.queue, i, tArr.getClass());
            }
            System.arraycopy(this.queue, 0, tArr, 0, i);
            if (tArr.length > i) {
                tArr[i] = null;
            }
            return tArr;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        try {
            return Arrays.toString(this.queue);
        } catch (NullPointerException unused) {
            return "null";
        }
    }

    public PriorityBlockingSupportUpdateQueue(int i, Comparator<? super E> comparator) {
        if (i >= 1) {
            ReentrantLock reentrantLock = new ReentrantLock();
            this.lock = reentrantLock;
            this.notEmpty = reentrantLock.newCondition();
            this.comparator = comparator;
            this.queue = new Object[i];
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a A[LOOP:0: B:21:0x0058->B:22:0x005a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public PriorityBlockingSupportUpdateQueue(java.util.Collection<? extends E> r8) {
        /*
            r7 = this;
            r7.<init>()
            java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
            r0.<init>()
            r7.lock = r0
            java.util.concurrent.locks.Condition r0 = r0.newCondition()
            r7.notEmpty = r0
            boolean r0 = r8 instanceof java.util.SortedSet
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L22
            r0 = r8
            java.util.SortedSet r0 = (java.util.SortedSet) r0
            java.util.Comparator r0 = r0.comparator()
            r7.comparator = r0
            r0 = 1
        L20:
            r3 = 0
            goto L3d
        L22:
            boolean r0 = r8 instanceof java.util.concurrent.PriorityBlockingQueue
            if (r0 == 0) goto L3b
            r0 = r8
            java.util.concurrent.PriorityBlockingQueue r0 = (java.util.concurrent.PriorityBlockingQueue) r0
            java.util.Comparator r3 = r0.comparator()
            r7.comparator = r3
            java.lang.Class r0 = r0.getClass()
            java.lang.Class<java.util.concurrent.PriorityBlockingQueue> r3 = java.util.concurrent.PriorityBlockingQueue.class
            if (r0 != r3) goto L39
            r0 = 0
            goto L20
        L39:
            r0 = 0
            goto L3c
        L3b:
            r0 = 1
        L3c:
            r3 = 1
        L3d:
            java.lang.Object[] r8 = r8.toArray()
            int r4 = r8.length
            java.lang.Class r5 = r8.getClass()
            java.lang.Class<java.lang.Object[]> r6 = java.lang.Object[].class
            if (r5 == r6) goto L50
            java.lang.Class<java.lang.Object[]> r5 = java.lang.Object[].class
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r4, r5)
        L50:
            if (r0 == 0) goto L62
            if (r4 == r2) goto L58
            java.util.Comparator<? super E> r0 = r7.comparator
            if (r0 == 0) goto L62
        L58:
            if (r1 >= r4) goto L62
            r0 = r8[r1]
            r0.getClass()
            int r1 = r1 + 1
            goto L58
        L62:
            r7.queue = r8
            r7.size = r4
            if (r3 == 0) goto L6b
            r7.heapify()
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.rocket.core.PriorityBlockingSupportUpdateQueue.<init>(java.util.Collection):void");
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean add(E e) {
        return offer(e);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection) {
        return drainTo(collection, Integer.MAX_VALUE);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection, int i) {
        collection.getClass();
        if (collection != this) {
            if (i <= 0) {
                return 0;
            }
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                int min = Math.min(this.size, i);
                for (int i2 = 0; i2 < min; i2++) {
                    collection.add(this.queue[0]);
                    dequeue();
                }
                return min;
            } finally {
                reentrantLock.unlock();
            }
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(E e) {
        e.getClass();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        int i = this.size;
        Object[] objArr = this.queue;
        if (i < objArr.length) {
            try {
                Comparator<? super E> comparator = this.comparator;
                if (comparator == null) {
                    siftUpComparable(i, e, objArr);
                } else {
                    siftUpUsingComparator(i, e, objArr, comparator);
                }
                this.size = i + 1;
                this.notEmpty.signal();
                return true;
            } finally {
                reentrantLock.unlock();
            }
        }
        throw new IllegalStateException("can not offer new element");
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E e, long j, TimeUnit timeUnit) {
        return offer(e);
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long j, TimeUnit timeUnit) throws InterruptedException {
        E dequeue;
        long nanos = timeUnit.toNanos(j);
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lockInterruptibly();
        while (true) {
            try {
                dequeue = dequeue();
                if (dequeue != null || nanos <= 0) {
                    break;
                }
                nanos = this.notEmpty.awaitNanos(nanos);
            } finally {
                reentrantLock.unlock();
            }
        }
        return dequeue;
    }

    public boolean update(Callable<E> callable) {
        callable.getClass();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            try {
                E call = callable.call();
                if (!remove(call)) {
                    return false;
                }
                offer(call);
                return true;
            } finally {
                reentrantLock.unlock();
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return Integer.MAX_VALUE;
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e) {
        offer(e);
    }
}
