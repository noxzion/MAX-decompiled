package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class w1d {
    public static final w1d b = new w1d(new HashSet());
    public static final String c;
    public final gt6 a;

    static {
        int i = oze.a;
        c = Integer.toString(0, 36);
    }

    public w1d(Collection collection) {
        this.a = gt6.j(collection);
    }

    public static w1d b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(c);
        if (parcelableArrayList == null) {
            ez3.j0("Missing commands. Creating an empty SessionCommands");
            return b;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < parcelableArrayList.size(); i++) {
            hashSet.add(v1d.a((Bundle) parcelableArrayList.get(i)));
        }
        return new w1d(hashSet);
    }

    public final boolean a(int i) {
        oyb.c("Use contains(Command) for custom command", i != 0);
        Iterator<E> it = this.a.iterator();
        while (it.hasNext()) {
            if (((v1d) it.next()).a == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w1d) {
            return this.a.equals(((w1d) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
