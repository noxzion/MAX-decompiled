package defpackage;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class u23 extends t23 {
    public static void K(Iterable iterable, AbstractCollection abstractCollection) {
        if (iterable instanceof Collection) {
            abstractCollection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static void L(AbstractList abstractList, dyc dycVar) {
        Iterator it = dycVar.iterator();
        while (it.hasNext()) {
            abstractList.add(it.next());
        }
    }

    public static void M(AbstractList abstractList, Object[] objArr) {
        abstractList.addAll(Arrays.asList(objArr));
    }

    public static void N(ArrayList arrayList, u16 u16Var) {
        int iA;
        int iA2 = p23.A(arrayList);
        int i = 0;
        if (iA2 >= 0) {
            int i2 = 0;
            while (true) {
                Object obj = arrayList.get(i);
                if (!((Boolean) u16Var.invoke(obj)).booleanValue()) {
                    if (i2 != i) {
                        arrayList.set(i2, obj);
                    }
                    i2++;
                }
                if (i == iA2) {
                    break;
                } else {
                    i++;
                }
            }
            i = i2;
        }
        if (i >= arrayList.size() || i > (iA = p23.A(arrayList))) {
            return;
        }
        while (true) {
            arrayList.remove(iA);
            if (iA == i) {
                return;
            } else {
                iA--;
            }
        }
    }

    public static void O(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        arrayList.remove(p23.A(arrayList));
    }
}
