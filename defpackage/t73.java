package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class t73 {
    public final String a;
    public final Set b;
    public final Set c;
    public final int d;
    public final int e;
    public final i83 f;
    public final Set g;

    public t73(String str, Set set, Set set2, int i, int i2, i83 i83Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = i83Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static g68 a(pjb pjbVar) {
        pjb[] pjbVarArr = new pjb[0];
        g68 g68Var = new g68();
        g68Var.b = null;
        HashSet hashSet = new HashSet();
        g68Var.a = hashSet;
        g68Var.c = new HashSet();
        g68Var.d = 0;
        g68Var.e = 0;
        g68Var.g = new HashSet();
        hashSet.add(pjbVar);
        for (pjb pjbVar2 : pjbVarArr) {
            n06.j(pjbVar2, "Null interface");
        }
        Collections.addAll((HashSet) g68Var.a, pjbVarArr);
        return g68Var;
    }

    public static t73 b(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pjb.a(cls));
        for (Class cls2 : clsArr) {
            n06.j(cls2, "Null interface");
            hashSet.add(pjb.a(cls2));
        }
        return new t73(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new zx1(15, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
