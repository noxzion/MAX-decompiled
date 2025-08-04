package defpackage;

import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class pzd {
    public static final z80 a = new z80(Long.TYPE, null, "camera2.streamSpec.streamUseCase");
    public static final HashMap b;
    public static final HashMap c;

    static {
        HashMap map = new HashMap();
        b = map;
        HashMap map2 = new HashMap();
        c = map2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            rye ryeVar = rye.b;
            hashSet.add(ryeVar);
            rye ryeVar2 = rye.Y;
            hashSet.add(ryeVar2);
            map.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(ryeVar);
            hashSet2.add(ryeVar2);
            hashSet2.add(rye.c);
            map.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            rye ryeVar3 = rye.a;
            hashSet3.add(ryeVar3);
            map.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            rye ryeVar4 = rye.o;
            hashSet4.add(ryeVar4);
            map.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(ryeVar);
            hashSet5.add(ryeVar3);
            hashSet5.add(ryeVar4);
            map2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(ryeVar);
            hashSet6.add(ryeVar4);
            map2.put(3L, hashSet6);
        }
    }

    public static js1 a(ia3 ia3Var, long j) {
        z80 z80Var = a;
        if (ia3Var.l(z80Var) && ((Long) ia3Var.h(z80Var)).longValue() == j) {
            return null;
        }
        fc9 fc9VarE = fc9.e(ia3Var);
        fc9VarE.j(z80Var, Long.valueOf(j));
        return new js1(7, fc9VarE);
    }

    public static boolean b(rye ryeVar, long j, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (ryeVar != rye.X) {
            HashMap map = b;
            return map.containsKey(Long.valueOf(j)) && ((Set) map.get(Long.valueOf(j))).contains(ryeVar);
        }
        HashMap map2 = c;
        if (!map2.containsKey(Long.valueOf(j))) {
            return false;
        }
        Set set = (Set) map2.get(Long.valueOf(j));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((rye) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(ia3 ia3Var, rye ryeVar) {
        if (((Boolean) ia3Var.d(pye.q0, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        z80 z80Var = cq6.b;
        if (ia3Var.l(z80Var)) {
            return ryeVar.ordinal() == 0 && ((Integer) ia3Var.h(z80Var)).intValue() == 2;
        }
        return false;
    }
}
