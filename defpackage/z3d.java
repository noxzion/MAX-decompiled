package defpackage;

import android.animation.ObjectAnimator;
import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Property;
import android.util.Size;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.components.DependencyCycleException;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.http.HttpStatus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public abstract class z3d {
    public static final ns7 g;
    public static final gf6 j;
    public static final Object m = null;
    public static Integer n;
    public static Integer o;
    public static final int[] a = {1, 2, 3, 6};
    public static final int[] b = {48000, 44100, 32000};
    public static final int[] c = {24000, 22050, 16000};
    public static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    public static final int[] f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, HttpStatus.SC_EXPECTATION_FAILED, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final qzf h = new qzf(5);
    public static final z26 i = new z26();
    public static final lu7 k = new lu7();
    public static final s59 l = new s59();

    static {
        int i2 = 11;
        g = new ns7(i2);
        j = new gf6(i2);
    }

    public static hbc A(Context context, o10 o10Var, boolean z) {
        j10 j10Var = o10Var.a;
        if (j10Var == j10.Z) {
            f10 f10Var = o10Var.g;
            if (f10Var.a()) {
                return A(context, f10Var.g, z);
            }
            a10 a10Var = f10Var.f;
            if (a10Var != null) {
                return y(context, a10Var.c, a10Var.o, z);
            }
        } else {
            if (j10Var == j10.c) {
                a10 a10Var2 = o10Var.b;
                return y(context, a10Var2.c, a10Var2.o, z);
            }
            boolean zJ = ete.J(o10Var);
            v00 v00Var = o10Var.j;
            if (zJ) {
                if (!z) {
                    return null;
                }
                a10 a10Var3 = v00Var.d.b;
                return y(context, a10Var3.c, a10Var3.o, z);
            }
            if (o10Var.a == j10.o) {
                return z(context, o10Var.d, z);
            }
            if (ete.L(o10Var)) {
                return z(context, v00Var.d.d, z);
            }
        }
        return null;
    }

    public static String B(String str) {
        if (r1g.p(str)) {
            udd.T("z3d", "getStickerToken: response is empty or null", new Object[0]);
            return null;
        }
        try {
            JSONObject jSONObject = new JSONArray(str).getJSONObject(0);
            if (jSONObject.has(ApiProtocol.KEY_TOKEN)) {
                return jSONObject.getString(ApiProtocol.KEY_TOKEN);
            }
            return null;
        } catch (JSONException e2) {
            udd.s("z3d", "getStickerToken: error", e2);
            return null;
        }
    }

    public static final ArrayList C(int i2) {
        fz6 fz6Var = new fz6(i2, 23, 1);
        ArrayList arrayList = new ArrayList(q23.H(fz6Var, 10));
        Iterator it = fz6Var.iterator();
        while (((ez6) it).c) {
            arrayList.add(new zie(((ez6) it).a()));
        }
        return arrayList;
    }

    public static boolean D() {
        return jq0.d;
    }

    public static LinkedHashSet E(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(ju7.S(objArr.length));
        cs.e0(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static Set F(Iterable iterable, Set set) {
        Collection<?> collectionS0 = iterable instanceof Collection ? (Collection) iterable : o23.s0(iterable);
        if (collectionS0.isEmpty()) {
            return o23.w0(set);
        }
        if (!(collectionS0 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionS0);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!collectionS0.contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static final ArrayList G(int i2) {
        fz6 fz6Var = new fz6(i2, 59, 1);
        ArrayList arrayList = new ArrayList(q23.H(fz6Var, 10));
        Iterator it = fz6Var.iterator();
        while (((ez6) it).c) {
            arrayList.add(new zie(((ez6) it).a()));
        }
        return arrayList;
    }

    public static ye6 H(String... strArr) throws CloneNotSupportedException {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
        Object objClone = strArr.clone();
        if (objClone == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        }
        String[] strArr2 = (String[]) objClone;
        int length = strArr2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr2[i2];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null".toString());
            }
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            strArr2[i2] = h0e.B0(str).toString();
        }
        dz6 dz6VarQ = gwf.Q(new fz6(0, strArr2.length - 1, 1), 2);
        int i3 = dz6VarQ.a;
        int i4 = dz6VarQ.b;
        int i5 = dz6VarQ.c;
        if (i5 < 0 ? i3 >= i4 : i3 <= i4) {
            while (true) {
                String str2 = strArr2[i3];
                String str3 = strArr2[i3 + 1];
                j(str2);
                l(str3, str2);
                if (i3 == i4) {
                    break;
                }
                i3 += i5;
            }
        }
        return new ye6(strArr2);
    }

    public static LinkedHashSet I(Set set, Collection collection) {
        Integer numValueOf = collection instanceof Collection ? Integer.valueOf(collection.size()) : null;
        LinkedHashSet linkedHashSet = new LinkedHashSet(ju7.S(numValueOf != null ? set.size() + numValueOf.intValue() : set.size() * 2));
        linkedHashSet.addAll(set);
        u23.K(collection, linkedHashSet);
        return linkedHashSet;
    }

    public static void J(AtomicLong atomicLong, long j2) {
        long j3;
        long j4;
        do {
            j3 = atomicLong.get();
            if (j3 == Long.MAX_VALUE) {
                return;
            }
            j4 = j3 - j2;
            if (j4 < 0) {
                xs7.F(new IllegalStateException(us8.i(j4, "More produced than requested: ")));
                j4 = 0;
            }
        } while (!atomicLong.compareAndSet(j3, j4));
    }

    public static int K(int i2, yze yzeVar) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return yzeVar.v() + 1;
            case 7:
                return yzeVar.A() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case Protos.Attaches.Attach.PRESENT /* 12 */:
            case 13:
            case Protos.Attaches.Attach.LOCATION /* 14 */:
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return 256 << (i2 - 8);
            default:
                return -1;
        }
    }

    public static void L(RecyclerView recyclerView, Runnable runnable) {
        g(recyclerView, 0, 5, runnable, null);
    }

    public static final lg7 M(View view, float f2, float f3, long j2, long j3) {
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(f(view, View.SCALE_X, f2, f3, j2, j3, 96));
        lg7VarC.add(f(view, View.SCALE_Y, f2, f3, j2, j3, 96));
        return hwf.a(lg7VarC);
    }

    public static Set N(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return qw4.a;
        }
        if (length == 1) {
            return Collections.singleton(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(ju7.S(objArr.length));
        cs.e0(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static int O(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 1) {
            return 90;
        }
        if (i2 == 2) {
            return 180;
        }
        if (i2 == 3) {
            return 270;
        }
        throw new IllegalArgumentException(wn6.h(i2, "Unsupported surface rotation: "));
    }

    public static final void P(bve bveVar) {
        bveVar.e(f87.class, new vrd(3));
        bveVar.e(lwd.class, new n5b(29));
        bveVar.e(qwd.class, new yud(0));
    }

    public static final void Q(bve bveVar) {
        bveVar.c(z24.class, new w8d(23));
    }

    public static void R(String str, Writer writer) throws IOException {
        writer.write(34);
        int length = str.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\\' || cCharAt == '\"' || cCharAt <= 31) {
                if (i3 > i2) {
                    writer.write(str, i2, i3 - i2);
                }
                writer.write(92);
                if (cCharAt == '\f') {
                    writer.write(HttpStatus.SC_PROCESSING);
                } else if (cCharAt == '\r') {
                    writer.write(114);
                } else if (cCharAt != '\"' && cCharAt != '/' && cCharAt != '\\') {
                    switch (cCharAt) {
                        case '\b':
                            writer.write(98);
                            break;
                        case '\t':
                            writer.write(116);
                            break;
                        case '\n':
                            writer.write(110);
                            break;
                        default:
                            writer.write(117);
                            writer.write(ct0.v((cCharAt >> '\f') & 15));
                            writer.write(ct0.v((cCharAt >> '\b') & 15));
                            writer.write(ct0.v((cCharAt >> 4) & 15));
                            writer.write(ct0.v(cCharAt & 15));
                            break;
                    }
                } else {
                    writer.write(cCharAt);
                }
                i2 = i3 + 1;
            }
        }
        if (length > i2) {
            writer.write(str, i2, length - i2);
        }
        writer.write(34);
    }

    public static a73 a() {
        return new a73(null);
    }

    public static long b(AtomicLong atomicLong, long j2) {
        long j3;
        do {
            j3 = atomicLong.get();
            if (j3 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j3, c(j3, j2)));
        return j3;
    }

    public static long c(long j2, long j3) {
        long j4 = j2 + j3;
        if (j4 < 0) {
            return Long.MAX_VALUE;
        }
        return j4;
    }

    public static void d(Context context, o10 o10Var, ywa ywaVar, boolean z, boolean z2) {
        hbc hbcVarA;
        Object obj;
        Object obj2;
        Object obj3 = ywaVar.e;
        if (obj3 == null || ((tr6) obj3).i == null) {
            hbc hbcVarA2 = A(context, o10Var, z);
            if (hbcVarA2 != null && (obj2 = ywaVar.e) != null) {
                ur6 ur6VarB = ur6.b((tr6) obj2);
                ur6VarB.d = hbcVarA2;
                ywaVar.e = ur6VarB.a();
            }
            if (z || !z2 || (hbcVarA = A(context, o10Var, true)) == null || (obj = ywaVar.e) == null) {
                return;
            }
            ur6 ur6VarB2 = ur6.b((tr6) obj);
            ur6VarB2.d = hbcVarA;
            ywaVar.f = ur6VarB2.a();
        }
    }

    public static final ObjectAnimator e(View view, Property property, float f2, float f3, long j2, long j3, int i2, int i3) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f2, f3);
        objectAnimatorOfFloat.setDuration(j2);
        objectAnimatorOfFloat.setStartDelay(j3);
        objectAnimatorOfFloat.setRepeatMode(i2);
        objectAnimatorOfFloat.setRepeatCount(i3);
        return objectAnimatorOfFloat;
    }

    public static /* synthetic */ ObjectAnimator f(View view, Property property, float f2, float f3, long j2, long j3, int i2) {
        return e(view, property, f2, f3, j2, (i2 & 16) != 0 ? 0L : j3, 1, 0);
    }

    public static final void g(final RecyclerView recyclerView, final int i2, final int i3, final Runnable runnable, final Runnable runnable2) {
        if (recyclerView == null) {
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        Handler handler = recyclerView.getHandler();
        if (handler != null && handler.hasMessages(61453)) {
            recyclerView.getHandler().removeMessages(61453, runnable);
        }
        if (!recyclerView.Z() && Looper.getMainLooper().isCurrentThread()) {
            runnable.run();
            return;
        }
        if (i2 == i3) {
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        Runnable runnable3 = new Runnable() { // from class: f7c
            @Override // java.lang.Runnable
            public final void run() {
                z3d.g(recyclerView, i2 + 1, i3, runnable, runnable2);
            }
        };
        Message messageObtain = Message.obtain(recyclerView.getHandler(), runnable3);
        messageObtain.what = 61453;
        messageObtain.obj = runnable;
        Handler handler2 = recyclerView.getHandler();
        if (handler2 != null) {
            handler2.sendMessageAtFrontOfQueue(messageObtain);
        } else {
            recyclerView.post(runnable3);
        }
    }

    public static u3d h(u3d u3dVar) {
        ht7 ht7Var = u3dVar.a;
        ht7Var.b();
        return ht7Var.x0 > 0 ? u3dVar : u3d.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean i(defpackage.yze r20, defpackage.ti5 r21, int r22, defpackage.le4 r23) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z3d.i(yze, ti5, int, le4):boolean");
    }

    public static void j(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty".toString());
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('!' > cCharAt || '~' < cCharAt) {
                throw new IllegalArgumentException(nze.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i2), str).toString());
            }
        }
    }

    public static int k(Context context, String str) {
        int iC;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        String strD = gp.d(str);
        if (strD != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int iMyUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName)) {
                AppOpsManager appOpsManagerC = hp.c(context);
                iC = hp.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                if (iC == 0) {
                    iC = hp.a(appOpsManagerC, strD, iMyUid, hp.b(context));
                }
            } else {
                iC = gp.c((AppOpsManager) gp.a(context, AppOpsManager.class), strD, packageName);
            }
            if (iC != 0) {
                return -2;
            }
        }
        return 0;
    }

    public static void l(String str, String str2) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && (' ' > cCharAt || '~' < cCharAt)) {
                StringBuilder sb = new StringBuilder();
                sb.append(nze.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i2), str2));
                sb.append(nze.p(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static void m(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (xx3 xx3Var : (Set) it2.next()) {
                        for (oe4 oe4Var : xx3Var.a.c) {
                            if (oe4Var.c == 0) {
                                Set<xx3> set = (Set) map.get(new yx3(oe4Var.a, oe4Var.b == 2));
                                if (set != null) {
                                    for (xx3 xx3Var2 : set) {
                                        xx3Var.b.add(xx3Var2);
                                        xx3Var2.c.add(xx3Var);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    xx3 xx3Var3 = (xx3) it4.next();
                    if (xx3Var3.c.isEmpty()) {
                        hashSet2.add(xx3Var3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    xx3 xx3Var4 = (xx3) hashSet2.iterator().next();
                    hashSet2.remove(xx3Var4);
                    i2++;
                    Iterator it5 = xx3Var4.b.iterator();
                    while (it5.hasNext()) {
                        xx3 xx3Var5 = (xx3) it5.next();
                        xx3Var5.c.remove(xx3Var4);
                        if (xx3Var5.c.isEmpty()) {
                            hashSet2.add(xx3Var5);
                        }
                    }
                }
                if (i2 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it6 = hashSet.iterator();
                while (it6.hasNext()) {
                    xx3 xx3Var6 = (xx3) it6.next();
                    if (!xx3Var6.c.isEmpty() && !xx3Var6.b.isEmpty()) {
                        arrayList2.add(xx3Var6.a);
                    }
                }
                throw new DependencyCycleException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
            t73 t73Var = (t73) it.next();
            xx3 xx3Var7 = new xx3(t73Var);
            for (pjb pjbVar : t73Var.b) {
                boolean z = !(t73Var.e == 0);
                yx3 yx3Var = new yx3(pjbVar, z);
                if (!map.containsKey(yx3Var)) {
                    map.put(yx3Var, new HashSet());
                }
                Set set2 = (Set) map.get(yx3Var);
                if (!set2.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + pjbVar + ".");
                }
                set2.add(xx3Var7);
            }
        }
    }

    public static final Map n(Map map) {
        Object kccVar;
        try {
            kccVar = map.keySet();
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Object obj = qw4.a;
        if (kccVar instanceof kcc) {
            kccVar = obj;
        }
        return h2g.j(new wwc(27, (Iterable) kccVar));
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Serializable, long[]] */
    public static final gt5 o(Map map) {
        gt5 gt5Var = new gt5(0);
        for (Map.Entry entry : map.entrySet()) {
            r72 r72Var = (r72) entry.getKey();
            Object value = entry.getValue();
            if (gu7.$EnumSwitchMapping$0[r72Var.ordinal()] == 1) {
                gt5Var.b = (long[]) value;
            }
        }
        return gt5Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [int[], java.io.Serializable] */
    public static final gt5 p(Collection collection) {
        gt5 gt5Var = new gt5(1);
        Iterator it = collection.iterator();
        int size = collection.size();
        ?? r2 = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            r2[i2] = ((fr5) it.next()).a;
        }
        gt5Var.b = r2;
        return gt5Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [ht5[], java.io.Serializable] */
    public static final gt5 q(List list) {
        gt5 gt5Var = new gt5(2);
        int size = list.size();
        ?? r2 = new ht5[size];
        for (int i2 = 0; i2 < size; i2++) {
            kr5 kr5Var = (kr5) list.get(i2);
            ht5 ht5Var = new ht5();
            ht5Var.a = kr5Var.a;
            ht5Var.b = kr5Var.b;
            ht5Var.c = kr5Var.c;
            String str = "";
            String str2 = kr5Var.d;
            if (str2 == null) {
                str2 = "";
            }
            ht5Var.d = str2;
            Long l2 = kr5Var.e;
            ht5Var.e = l2 != null ? l2.longValue() : -1L;
            String str3 = kr5Var.g;
            if (str3 == null) {
                str3 = "";
            }
            ht5Var.f = str3;
            String str4 = kr5Var.h;
            if (str4 == null) {
                str4 = "";
            }
            ht5Var.g = str4;
            String str5 = kr5Var.f;
            if (str5 != null) {
                str = str5;
            }
            ht5Var.h = str;
            r2[i2] = ht5Var;
        }
        gt5Var.b = r2;
        return gt5Var;
    }

    public static final EnumSet r(gt5 gt5Var) {
        Object next;
        int[] iArr = (int[]) gt5Var.b;
        EnumSet enumSetNoneOf = EnumSet.noneOf(fr5.class);
        for (int i2 : iArr) {
            fr5.b.getClass();
            pz4 pz4Var = fr5.Y;
            pz4Var.getClass();
            u1 u1Var = new u1(0, pz4Var);
            while (true) {
                if (!u1Var.hasNext()) {
                    next = null;
                    break;
                }
                next = u1Var.next();
                if (((fr5) next).a == i2) {
                    break;
                }
            }
            fr5 fr5Var = (fr5) next;
            if (fr5Var == null) {
                throw new IllegalStateException(("unsupported type " + i2).toString());
            }
            enumSetNoneOf.add(fr5Var);
        }
        return enumSetNoneOf;
    }

    public static final ArrayList s(gt5 gt5Var) {
        ht5[] ht5VarArr = (ht5[]) gt5Var.b;
        ArrayList arrayList = new ArrayList(ht5VarArr.length);
        for (ht5 ht5Var : ht5VarArr) {
            long j2 = ht5Var.a;
            String str = ht5Var.b;
            String str2 = ht5Var.c;
            String str3 = ht5Var.d;
            String str4 = (str3 == null || str3.length() == 0) ? null : str3;
            long j3 = ht5Var.e;
            Long lValueOf = j3 == -1 ? null : Long.valueOf(j3);
            String str5 = ht5Var.f;
            String str6 = (str5 == null || str5.length() == 0) ? null : str5;
            String str7 = ht5Var.g;
            String str8 = (str7 == null || str7.length() == 0) ? null : str7;
            String str9 = ht5Var.h;
            if (str9 == null || str9.length() == 0) {
                str9 = null;
            }
            arrayList.add(new kr5(j2, str, str2, str4, lValueOf, str9, str6, str8));
        }
        return arrayList;
    }

    public static int t(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || i4 >= 19) {
            return -1;
        }
        int i5 = b[i2];
        if (i5 == 44100) {
            return ((i3 % 2) + f[i4]) * 2;
        }
        int i6 = e[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }

    public static int u(Context context) {
        if (o == null) {
            ((o2a) vl.b()).f().getClass();
            Size sizeI = tf4.i(context);
            int iMin = (int) ((Math.min(sizeI.getWidth(), sizeI.getHeight()) / 3.0f) * 2.0f);
            if (iMin < 400) {
                iMin = 400;
            }
            o = Integer.valueOf(iMin);
        }
        return o.intValue();
    }

    public static String v(String str) {
        if (r1g.p(str)) {
            udd.R("z3d", null, "getPhotoToken: response is empty or null", Arrays.copyOf(new Object[0], 0));
            return null;
        }
        try {
            ArrayList arrayListW = w(str);
            if (arrayListW.size() > 0) {
                return (String) arrayListW.get(0);
            }
            return null;
        } catch (Exception e2) {
            udd.s("z3d", "getPhotoToken: exception while getting photo token from response", e2);
            return null;
        }
    }

    public static ArrayList w(String str) throws Exception {
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("error_msg")) {
                udd.p("z3d", "getPhotoToken: got json error: %s", jSONObject.getString("error_msg"));
                return arrayList;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("photos");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                arrayList.add(jSONObject2.getJSONObject(itKeys.next()).getString(ApiProtocol.KEY_TOKEN));
            }
            return arrayList;
        } catch (Exception e2) {
            udd.q("z3d", "exception while parsing photo upload response: " + e2.getMessage());
            throw e2;
        }
    }

    public static int x(int i2, int i3, boolean z) {
        int i4 = z ? ((i3 - i2) + 360) % 360 : (i3 + i2) % 360;
        if (hwf.l(2, "CameraOrientationUtil")) {
            StringBuilder sbI = rf0.i("getRelativeImageRotation: destRotationDegrees=", i2, ", sourceRotationDegrees=", i3, ", isOppositeFacing=");
            sbI.append(z);
            sbI.append(", result=");
            sbI.append(i4);
        }
        return i4;
    }

    public static hbc y(Context context, int i2, int i3, boolean z) {
        int i4;
        int iU = u(context);
        if (n == null) {
            ((o2a) vl.b()).f().getClass();
            Size sizeI = tf4.i(context);
            n = Integer.valueOf(Math.max(sizeI.getWidth(), sizeI.getHeight()));
        }
        int iIntValue = n.intValue();
        if (z) {
            iIntValue = iU;
        }
        if (i3 * i2 < iIntValue * iIntValue) {
            return null;
        }
        if (i3 <= iIntValue && i2 <= iIntValue) {
            return null;
        }
        if (i3 > i2) {
            int i5 = (int) ((i2 / i3) * iIntValue);
            i4 = iIntValue;
            iIntValue = i5;
        } else {
            i4 = (int) ((i3 / i2) * iIntValue);
        }
        return new hbc(iIntValue, z ? iU : 2048.0f, i4);
    }

    public static hbc z(Context context, n10 n10Var, boolean z) {
        int i2;
        int i3 = n10Var.e;
        int i4 = n10Var.f;
        hbc hbcVarY = y(context, i3, i4, z);
        if (hbcVarY == null && (i2 = n10Var.e) > 0 && i4 > 0) {
            hbcVarY = new hbc(i2, z ? u(context) : 2048.0f, i4);
        }
        return hbcVarY;
    }
}
