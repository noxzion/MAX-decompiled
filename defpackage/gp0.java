package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.SavedStateHandlesVM;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.json.internal.JsonDecodingException;
import kotlinx.serialization.json.internal.JsonEncodingException;
import one.me.messages.list.loader.MessageModel;
import org.apache.http.HttpStatus;
import ru.ok.tamtam.workmanager.BacklogWorker;

/* loaded from: classes2.dex */
public abstract class gp0 {
    public static final ns7 h;
    public static final gf6 j;
    public static boolean k;
    public static AnimatedFactoryV2Impl l;
    public static final int[] a = {1, 2, 3, 6};
    public static final int[] b = {48000, 44100, 32000};
    public static final int[] c = {24000, 22050, 16000};
    public static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    public static final int[] f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, HttpStatus.SC_EXPECTATION_FAILED, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final lq6 g = new lq6("SVG", ".svg");
    public static final lu7 i = new lu7();

    static {
        int i2 = 16;
        h = new ns7(i2);
        j = new gf6(i2);
    }

    public static d4b A() {
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        Map mapN = z3d.n(allStackTraces);
        Throwable th = null;
        try {
            Throwable th2 = null;
            Throwable th3 = null;
            Throwable th4 = null;
            for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                Thread key = entry.getKey();
                StackTraceElement[] value = entry.getValue();
                String str = key.getName() + " (state=" + key.getState() + ", pid=" + key.getId() + ")";
                if (p0e.M(key.getName(), "main", true)) {
                    th4 = new Throwable(str);
                    th4.setStackTrace(value);
                } else if (th3 != null) {
                    Throwable th5 = new Throwable(str, th3);
                    th5.setStackTrace(value);
                    th3 = th5;
                } else {
                    th2 = new Throwable(str);
                    th2.setStackTrace(value);
                    th3 = th2;
                }
            }
            if (th4 != null && th2 != null) {
                th2.initCause(th4);
            }
            th = th3;
        } catch (Throwable unused) {
        }
        return new d4b(mapN, 10, th);
    }

    public static Set B() {
        return Collections.newSetFromMap(new IdentityHashMap());
    }

    public static final Object C(r72 r72Var, ws8 ws8Var) {
        if (og5.$EnumSwitchMapping$0[r72Var.ordinal()] == 1) {
            return uzc.b(ws8Var);
        }
        try {
            ws8Var.z();
            return null;
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT == 0) {
                return null;
            }
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            throw th;
        }
    }

    public static void D(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, TextView textView) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        c(textView, drawable);
        c(textView, drawable2);
        c(textView, drawable3);
        c(textView, drawable4);
    }

    public static int E(int i2) {
        return (int) (Integer.rotateLeft((int) (i2 * (-862048943)), 15) * 461845907);
    }

    public static int F(Object obj) {
        return E(obj == null ? 0 : obj.hashCode());
    }

    public static wsf G(ftf ftfVar, Integer num, juf jufVar) {
        BacklogWorker backlogWorker;
        cfa cfaVar = (cfa) ((bfa) new bfa(BacklogWorker.class).setBackoffCriteria(he0.b, num.longValue(), TimeUnit.SECONDS)).build();
        if (jufVar != null && (backlogWorker = BacklogWorker.Y) != null) {
            synchronized (backlogWorker.c) {
                udd.p("BACKLOG_WORKER", "stayAlive, isRunning = %b", Boolean.valueOf(backlogWorker.X));
                backlogWorker.o.add(jufVar.a);
            }
        }
        a35 a35Var = a35.b;
        ftfVar.getClass();
        List listSingletonList = Collections.singletonList(cfaVar);
        itf itfVar = (itf) ftfVar;
        if (listSingletonList.isEmpty()) {
            throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
        }
        return new wsf(itfVar, "BACKLOG_WORKER", a35Var, listSingletonList);
    }

    public static final List H(MessageModel messageModel) {
        ArrayList arrayList;
        pg7 i68Var;
        rz rzVar = messageModel.y0.d;
        boolean z = rzVar instanceof sy7;
        hw4 hw4Var = hw4.a;
        if (!z && !(rzVar instanceof pc5)) {
            return hw4Var;
        }
        if (rzVar instanceof w13) {
            List<q13> list = ((w13) rzVar).b;
            arrayList = new ArrayList(q23.H(list, 10));
            for (q13 q13Var : list) {
                if (q13Var instanceof tp6) {
                    tp6 tp6Var = (tp6) q13Var;
                    i68Var = new b68(messageModel.a, tp6Var.a, rzVar, tp6Var, null, 48);
                } else {
                    if (!(q13Var instanceof q1f)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    q1f q1fVar = (q1f) q13Var;
                    i68Var = new i68(messageModel.a, q1fVar.a, rzVar, q1fVar);
                }
                arrayList.add(i68Var);
            }
        } else {
            if (rzVar instanceof qhd) {
                tp6 tp6Var2 = ((qhd) rzVar).c;
                return Collections.singletonList(new b68(messageModel.a, tp6Var2.a, rzVar, tp6Var2, null, 48));
            }
            if (rzVar instanceof wid) {
                q1f q1fVar2 = ((wid) rzVar).c;
                return Collections.singletonList(new i68(messageModel.a, q1fVar2.a, rzVar, q1fVar2));
            }
            if (!(rzVar instanceof pc5)) {
                return hw4Var;
            }
            arrayList = new ArrayList();
            pc5 pc5Var = (pc5) rzVar;
            tp6 tp6Var3 = pc5Var.k;
            if (tp6Var3 != null) {
                arrayList.add(new b68(messageModel.a, tp6Var3.a, rzVar, tp6Var3, pc5Var.c, 16));
            } else {
                q1f q1fVar3 = pc5Var.l;
                if (q1fVar3 != null) {
                    arrayList.add(new i68(messageModel.a, q1fVar3.a, rzVar, q1fVar3, pc5Var.c));
                }
            }
        }
        return arrayList;
    }

    public static void I(nr0 nr0Var, byte[] bArr) {
        long j2;
        int length = bArr.length;
        int i2 = 0;
        do {
            byte[] bArr2 = nr0Var.X;
            int i3 = nr0Var.Y;
            int i4 = nr0Var.Z;
            if (bArr2 != null) {
                while (i3 < i4) {
                    int i5 = i2 % length;
                    bArr2[i3] = (byte) (bArr2[i3] ^ bArr[i5]);
                    i3++;
                    i2 = i5 + 1;
                }
            }
            j2 = nr0Var.o;
            if (j2 == nr0Var.a.b) {
                throw new IllegalStateException("no more bytes".toString());
            }
        } while (nr0Var.d(j2 == -1 ? 0L : j2 + (nr0Var.Z - nr0Var.Y)) != -1);
    }

    public static final void J(bve bveVar) {
        bveVar.e(qna.class, new vz9(13));
        bveVar.e(dna.class, new vz9(14));
    }

    public static final JsonEncodingException a(syc sycVar) {
        return new JsonEncodingException("Value of type '" + sycVar.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + sycVar.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final JsonDecodingException b(String str, CharSequence charSequence, int i2) {
        StringBuilder sbN = me4.n(str, "\nJSON input: ");
        if (charSequence.length() >= 200) {
            if (i2 == -1) {
                int length = charSequence.length() - 60;
                if (length > 0) {
                    charSequence = "....." + charSequence.subSequence(length, charSequence.length()).toString();
                }
            } else {
                int i3 = i2 - 30;
                int i4 = i2 + 30;
                String str2 = i3 <= 0 ? "" : ".....";
                String str3 = i4 >= charSequence.length() ? "" : ".....";
                StringBuilder sbL = hr1.l(str2);
                if (i3 < 0) {
                    i3 = 0;
                }
                int length2 = charSequence.length();
                if (i4 > length2) {
                    i4 = length2;
                }
                sbL.append(charSequence.subSequence(i3, i4).toString());
                sbL.append(str3);
                charSequence = sbL.toString();
            }
        }
        sbN.append((Object) charSequence);
        String string = sbN.toString();
        if (i2 >= 0) {
            string = "Unexpected JSON token at offset " + i2 + ": " + string;
        }
        return new JsonDecodingException(string);
    }

    public static void c(View view, Drawable drawable) {
        if (drawable instanceof AnimationDrawable) {
            AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
            Objects.requireNonNull(animationDrawable);
            view.post(new oc4(3, animationDrawable));
        }
    }

    public static i63 d(u16... u16VarArr) {
        if (u16VarArr.length > 0) {
            return new i63(0, u16VarArr);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static int e(Comparable comparable, Comparable comparable2) {
        if (comparable != null && comparable2 != null) {
            return comparable.compareTo(comparable2);
        }
        if (comparable != null || comparable2 != null) {
            if (comparable == null && comparable2 != null) {
                return -1;
            }
            if (comparable != null && comparable2 == null) {
                return 1;
            }
        }
        return 0;
    }

    public static int f(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final tkc g(pb9 pb9Var) {
        ns7 ns7Var = h;
        LinkedHashMap linkedHashMap = pb9Var.a;
        zkc zkcVar = (zkc) linkedHashMap.get(ns7Var);
        if (zkcVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        cbf cbfVar = (cbf) linkedHashMap.get(i);
        if (cbfVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(j);
        String str = (String) linkedHashMap.get(dr9.X);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        ykc ykcVarD = zkcVar.y().d();
        wkc wkcVar = ykcVarD instanceof wkc ? (wkc) ykcVarD : null;
        if (wkcVar == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        SavedStateHandlesVM savedStateHandlesVMR = r(cbfVar);
        tkc tkcVar = (tkc) savedStateHandlesVMR.b.get(str);
        if (tkcVar != null) {
            return tkcVar;
        }
        Class[] clsArr = tkc.f;
        wkcVar.b();
        Bundle bundle2 = wkcVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = wkcVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = wkcVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            wkcVar.c = null;
        }
        tkc tkcVarO = kjd.o(bundle3, bundle);
        savedStateHandlesVMR.b.put(str, tkcVarO);
        return tkcVarO;
    }

    public static final void h(zkc zkcVar) {
        ob7 ob7Var = zkcVar.R().d;
        if (ob7Var != ob7.b && ob7Var != ob7.c) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (zkcVar.y().d() == null) {
            wkc wkcVar = new wkc(zkcVar.y(), (cbf) zkcVar);
            zkcVar.y().f("androidx.lifecycle.internal.SavedStateHandlesProvider", wkcVar);
            zkcVar.R().a(new d6c(7, wkcVar));
        }
    }

    public static boolean i(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static w3d j(Set set, u1b u1bVar) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof w3d)) {
                set.getClass();
                return new w3d(set, u1bVar);
            }
            w3d w3dVar = (w3d) set;
            u1b u1bVar2 = w3dVar.b;
            u1bVar2.getClass();
            return new w3d((Set) w3dVar.a, new y1b(Arrays.asList(u1bVar2, u1bVar)));
        }
        Set set2 = (SortedSet) set;
        if (!(set2 instanceof w3d)) {
            set2.getClass();
            return new x3d(set2, u1bVar);
        }
        w3d w3dVar2 = (w3d) set2;
        u1b u1bVar3 = w3dVar2.b;
        u1bVar3.getClass();
        return new x3d((SortedSet) w3dVar2.a, new y1b(Arrays.asList(u1bVar3, u1bVar)));
    }

    public static final int k(RecyclerView recyclerView, float f2) {
        LinearLayoutManager linearLayoutManagerQ = q(recyclerView);
        if (linearLayoutManagerQ == null) {
            throw new IllegalStateException("Only LinearLayoutManager is supported");
        }
        if (f2 == 1.0f) {
            return linearLayoutManagerQ.X0();
        }
        if (f2 == 0.0f) {
            return linearLayoutManagerQ.Y0();
        }
        int iY0 = linearLayoutManagerQ.Y0();
        View viewR = linearLayoutManagerQ.r(iY0);
        return (viewR == null || ((float) (recyclerView.getMeasuredHeight() - viewR.getTop())) < ((float) viewR.getMeasuredHeight()) * f2) ? linearLayoutManagerQ.X0() : iY0;
    }

    public static kme l(RecyclerView recyclerView) {
        kme kmeVar = new kme(new ga3(3));
        kmeVar.v(recyclerView);
        return kmeVar;
    }

    public static int m(int i2, int i3) {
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

    public static final int n(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        return -1;
    }

    public static final int o(Cursor cursor, String str) {
        String strD0;
        int iN = n(cursor, str);
        if (iN >= 0) {
            return iN;
        }
        try {
            strD0 = cs.d0(cursor.getColumnNames(), null, 63);
        } catch (Exception unused) {
            strD0 = "unknown";
        }
        throw new IllegalArgumentException(me4.j("column '", str, "' does not exist. Available columns: ", strD0));
    }

    public static final GridLayoutManager p(RecyclerView recyclerView) {
        a layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return (GridLayoutManager) layoutManager;
        }
        return null;
    }

    public static final LinearLayoutManager q(RecyclerView recyclerView) {
        a layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return (LinearLayoutManager) layoutManager;
        }
        return null;
    }

    public static final SavedStateHandlesVM r(cbf cbfVar) {
        return (SavedStateHandlesVM) new w4g(cbfVar.v(), new vkc(), cbfVar instanceof le6 ? ((le6) cbfVar).o() : fw3.b, 17).u(m7c.a(SavedStateHandlesVM.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final yqd s(RecyclerView recyclerView) {
        Object tag = recyclerView.getTag(v9a.a);
        if (tag instanceof yqd) {
            return (yqd) tag;
        }
        return null;
    }

    public static int t(Context context) {
        int iX = (context.getResources().getDisplayMetrics().widthPixels - (a24.X(12 * dh4.c().getDisplayMetrics().density) * 2)) / (a24.X(81 * dh4.c().getDisplayMetrics().density) + a24.X(4 * dh4.c().getDisplayMetrics().density));
        if (iX < 1) {
            return 1;
        }
        return iX;
    }

    public static int u(int i2, Object obj) {
        if (obj == null) {
            return i2 * 37;
        }
        if (!obj.getClass().isArray()) {
            return (i2 * 37) + obj.hashCode();
        }
        int length = Array.getLength(obj);
        for (int i3 = 0; i3 < length; i3++) {
            i2 = u(i2, Array.get(obj, i3));
        }
        return i2;
    }

    public static int v(Set set) {
        Iterator it = set.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i2 = ~(~(i2 + (next != null ? next.hashCode() : 0)));
        }
        return i2;
    }

    public static int w(Integer num) {
        int iIntValue = num.intValue();
        int[] iArrW = hr1.w(9);
        int length = iArrW.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                break;
            }
            int i4 = iArrW[i3];
            if (hr1.t(i4) == iIntValue) {
                i2 = i4;
                break;
            }
            i3++;
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public static v3d x(Set set, gt6 gt6Var) {
        a06.m(set, "set1");
        a06.m(gt6Var, "set2");
        return new v3d(set, gt6Var);
    }

    public static final void y(ope opeVar, String str) {
        opeVar.u(opeVar.b - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static /* synthetic */ void z(ope opeVar) {
        y(opeVar, "object");
        throw null;
    }
}
