package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class dc4 {
    public final String a;
    public final ea6 b;

    public dc4(Set set, ea6 ea6Var) {
        this.a = b(set);
        this.b = ea6Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            u90 u90Var = (u90) it.next();
            sb.append(u90Var.a);
            sb.append('/');
            sb.append(u90Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        ea6 ea6Var = this.b;
        synchronized (((HashSet) ea6Var.b)) {
            setUnmodifiableSet = Collections.unmodifiableSet((HashSet) ea6Var.b);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(' ');
        synchronized (((HashSet) ea6Var.b)) {
            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) ea6Var.b);
        }
        sb.append(b(setUnmodifiableSet2));
        return sb.toString();
    }
}
