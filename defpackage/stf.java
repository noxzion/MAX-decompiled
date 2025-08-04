package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.facebook.animated.gif.GifImage;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class stf implements cf8, ho4, m7, hcf {
    public Object a;
    public Object b;
    public Object c;
    public Object o;

    public /* synthetic */ stf(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.o = obj4;
    }

    @Override // defpackage.cf8
    public void A(int i, se8 se8Var, i78 i78Var) {
        if (z(i, se8Var)) {
            ((jn) this.b).P(F(i78Var, se8Var));
        }
    }

    @Override // defpackage.ho4
    public void B(int i, se8 se8Var) {
        if (z(i, se8Var)) {
            ((fo4) this.c).b();
        }
    }

    @Override // defpackage.ho4
    public void C(int i, se8 se8Var) {
        if (z(i, se8Var)) {
            ((fo4) this.c).a();
        }
    }

    @Override // defpackage.ho4
    public void D(int i, se8 se8Var) {
        if (z(i, se8Var)) {
            ((fo4) this.c).f();
        }
    }

    @Override // defpackage.cf8
    public void E(int i, se8 se8Var, i78 i78Var) {
        if (z(i, se8Var)) {
            ((jn) this.b).o(F(i78Var, se8Var));
        }
    }

    public i78 F(i78 i78Var, se8 se8Var) {
        v83 v83Var = (v83) this.o;
        Object obj = this.a;
        long j = i78Var.e;
        long jV = v83Var.v(j, obj);
        long j2 = i78Var.f;
        long jV2 = v83Var.v(j2, obj);
        if (jV == j && jV2 == j2) {
            return i78Var;
        }
        return new i78(i78Var.a, i78Var.b, (xu5) i78Var.g, i78Var.c, i78Var.d, jV, jV2);
    }

    public nu7 G(JSONArray jSONArray, w2d w2dVar) throws JSONException {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = jSONObject.getString("state");
            ge1 ge1VarK = x87.K(jSONObject);
            ke1 ke1Var = (ke1) this.a;
            if (ge1VarK.equals(ke1Var.a)) {
                ke1Var.q = ((b79) this.c).h(jSONObject, w2dVar);
                ArrayList arrayListB = x87.B(jSONObject);
                ArrayList arrayList3 = ke1Var.d;
                arrayList3.clear();
                arrayList3.addAll(arrayListB);
                qb1 qb1Var = (qb1) this.b;
                qb1Var.n(jSONObject, "handleConversationParticipants", qb1Var.g(w2dVar, 2), true, w2dVar, w2dVar);
            } else if ("ACCEPTED".equals(string)) {
                arrayList.add(e(ge1VarK, jSONObject, w2dVar));
            } else if ("CALLED".equals(string)) {
                arrayList.add(j(ge1VarK, jSONObject, w2dVar));
            } else {
                hashSet.add(ge1VarK);
            }
            ie1 ie1VarD = ((lv1) this.o).D(jSONObject);
            if (ie1VarD != null) {
                arrayList2.add(ie1VarD);
            }
        }
        return new nu7(arrayList, arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H() {
        /*
            r8 = this;
            byte[] r0 = defpackage.nze.a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            monitor-enter(r8)
            java.lang.Object r1 = r8.b     // Catch: java.lang.Throwable -> L46
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch: java.lang.Throwable -> L46
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L46
        L10:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L48
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L46
            w0c r2 = (defpackage.w0c) r2     // Catch: java.lang.Throwable -> L46
            java.lang.Object r3 = r8.c     // Catch: java.lang.Throwable -> L46
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3     // Catch: java.lang.Throwable -> L46
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L46
            r4 = 64
            if (r3 < r4) goto L29
            goto L48
        L29:
            java.util.concurrent.atomic.AtomicInteger r3 = r2.a     // Catch: java.lang.Throwable -> L46
            int r3 = r3.get()     // Catch: java.lang.Throwable -> L46
            r4 = 5
            if (r3 < r4) goto L33
            goto L10
        L33:
            r1.remove()     // Catch: java.lang.Throwable -> L46
            java.util.concurrent.atomic.AtomicInteger r3 = r2.a     // Catch: java.lang.Throwable -> L46
            r3.incrementAndGet()     // Catch: java.lang.Throwable -> L46
            r0.add(r2)     // Catch: java.lang.Throwable -> L46
            java.lang.Object r3 = r8.c     // Catch: java.lang.Throwable -> L46
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3     // Catch: java.lang.Throwable -> L46
            r3.add(r2)     // Catch: java.lang.Throwable -> L46
            goto L10
        L46:
            r0 = move-exception
            goto La1
        L48:
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L46
            java.lang.Object r1 = r8.c     // Catch: java.lang.Throwable -> L9e
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch: java.lang.Throwable -> L9e
            r1.size()     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r1 = r8.o     // Catch: java.lang.Throwable -> L9e
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch: java.lang.Throwable -> L9e
            r1.size()     // Catch: java.lang.Throwable -> L9e
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L46
            monitor-exit(r8)
            int r1 = r0.size()
            r2 = 0
        L5e:
            if (r2 >= r1) goto L9d
            java.lang.Object r3 = r0.get(r2)
            w0c r3 = (defpackage.w0c) r3
            java.util.concurrent.ExecutorService r4 = r8.m()
            y0c r5 = r3.c
            qw9 r6 = r5.E0
            stf r6 = r6.a
            byte[] r6 = defpackage.nze.a
            r4.execute(r3)     // Catch: java.lang.Throwable -> L76 java.util.concurrent.RejectedExecutionException -> L78
            goto L92
        L76:
            r8 = move-exception
            goto L95
        L78:
            r4 = move-exception
            java.io.InterruptedIOException r6 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L76
            java.lang.String r7 = "executor rejected"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L76
            r6.initCause(r4)     // Catch: java.lang.Throwable -> L76
            r5.j(r6)     // Catch: java.lang.Throwable -> L76
            nn1 r4 = r3.b     // Catch: java.lang.Throwable -> L76
            r4.r(r5, r6)     // Catch: java.lang.Throwable -> L76
            qw9 r4 = r5.E0
            stf r4 = r4.a
            r4.p(r3)
        L92:
            int r2 = r2 + 1
            goto L5e
        L95:
            qw9 r0 = r5.E0
            stf r0 = r0.a
            r0.p(r3)
            throw r8
        L9d:
            return
        L9e:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L9e
            throw r0     // Catch: java.lang.Throwable -> L46
        La1:
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.stf.H():void");
    }

    public void I(int i, qjc qjcVar) {
        SparseArray sparseArray = (SparseArray) this.b;
        oyb.j("Exactly one SampleExporter can be added for each track type.", !oze.l(sparseArray, i));
        sparseArray.put(i, qjcVar);
    }

    public boolean J(int i) {
        return ((lqe) ((ArrayList) this.a).get(i)).a.size() > 1;
    }

    public void K(Uri uri) {
        this.o = null;
        if (uri != null) {
            ArrayList arrayList = new ArrayList();
            this.o = arrayList;
            arrayList.add(uri);
        }
    }

    public void L(CharSequence charSequence) {
        ((Intent) this.b).putExtra("android.intent.extra.TEXT", charSequence);
    }

    public void M() {
        ((Context) this.a).startActivity(Intent.createChooser(v(), (CharSequence) this.c));
    }

    public void a(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xm1 xm1Var = ((f31) it.next()).a;
            if (xm1Var.a == w8f.b) {
                linkedHashSet.add(xm1Var.b);
            }
        }
        Iterator it2 = ((LinkedHashMap) this.c).entrySet().iterator();
        while (it2.hasNext()) {
            ge1 ge1Var = (ge1) ((Map.Entry) it2.next()).getKey();
            if (!linkedHashSet.contains(ge1Var)) {
                ((LinkedHashSet) this.o).add(ge1Var);
                it2.remove();
            }
        }
    }

    public m80 b() {
        String strG = ((Integer) this.a) == null ? " audioSource" : "";
        if (((Integer) this.b) == null) {
            strG = strG.concat(" sampleRate");
        }
        if (((Integer) this.c) == null) {
            strG = hr1.g(strG, " channelCount");
        }
        if (((Integer) this.o) == null) {
            strG = hr1.g(strG, " audioFormat");
        }
        if (!strG.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strG));
        }
        int iIntValue = ((Integer) this.a).intValue();
        int iIntValue2 = ((Integer) this.b).intValue();
        int iIntValue3 = ((Integer) this.c).intValue();
        int iIntValue4 = ((Integer) this.o).intValue();
        m80 m80Var = new m80(iIntValue, iIntValue2, iIntValue3, iIntValue4);
        String strG2 = iIntValue == -1 ? " audioSource" : "";
        if (iIntValue2 <= 0) {
            strG2 = strG2.concat(" sampleRate");
        }
        if (iIntValue3 <= 0) {
            strG2 = hr1.g(strG2, " channelCount");
        }
        if (iIntValue4 == -1) {
            strG2 = hr1.g(strG2, " audioFormat");
        }
        if (strG2.isEmpty()) {
            return m80Var;
        }
        throw new IllegalArgumentException("Required settings missing or non-positive:".concat(strG2));
    }

    @Override // defpackage.hcf
    public int c(int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        int iIndexOfKey = sparseIntArray.indexOfKey(i);
        if (iIndexOfKey >= 0) {
            return sparseIntArray.valueAt(iIndexOfKey);
        }
        StringBuilder sbM = me4.m(i, "requested global type ", " does not belong to the adapter:");
        sbM.append(((zg9) this.c).c);
        throw new IllegalStateException(sbM.toString());
    }

    public synchronized void d() {
        try {
            Iterator it = ((ArrayDeque) this.b).iterator();
            while (it.hasNext()) {
                ((w0c) it.next()).c.d();
            }
            Iterator it2 = ((ArrayDeque) this.c).iterator();
            while (it2.hasNext()) {
                ((w0c) it2.next()).c.d();
            }
            Iterator it3 = ((ArrayDeque) this.o).iterator();
            while (it3.hasNext()) {
                ((y0c) it3.next()).d();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.hcf
    public void dispose() {
        SparseArray sparseArray = (SparseArray) ((og0) this.o).c;
        for (int size = sparseArray.size() - 1; size >= 0; size--) {
            if (((zg9) sparseArray.valueAt(size)) == ((zg9) this.c)) {
                sparseArray.removeAt(size);
            }
        }
    }

    public pja e(ge1 ge1Var, JSONObject jSONObject, w2d w2dVar) {
        qb1 qb1Var = (qb1) this.b;
        ac9 ac9VarF = qb1Var.f(jSONObject, ge1Var, "createAddOrUpdateParamsForAcceptedParticipant", qb1Var.h(w2dVar).a(), true);
        cc9 cc9VarR = x87.r(jSONObject);
        ArrayList arrayListB = x87.B(jSONObject);
        wia wiaVarT = x87.t(jSONObject);
        if (wiaVarT == null) {
            wiaVarT = ke1.r;
        }
        y41 y41VarM = x87.m(jSONObject);
        dja dr9Var = new dr9(14);
        dja dr9Var2 = new dr9(14);
        nfc nfcVar = new nfc(22, wiaVarT);
        nfc nfcVar2 = new nfc(22, ac9VarF);
        if (cc9VarR != null) {
            dr9Var = new nfc(22, cc9VarR);
        }
        dja djaVar = dr9Var;
        nfc nfcVar3 = new nfc(22, arrayListB);
        if (y41VarM != null) {
            dr9Var2 = new nfc(22, y41VarM);
        }
        return new pja(ge1Var, nfcVar, nfcVar2, djaVar, nfcVar3, dr9Var2, new nfc(22, ((b79) this.c).h(jSONObject, w2dVar)));
    }

    @Override // defpackage.hcf
    public int f(int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.a;
        int iIndexOfKey = sparseIntArray.indexOfKey(i);
        if (iIndexOfKey > -1) {
            return sparseIntArray.valueAt(iIndexOfKey);
        }
        og0 og0Var = (og0) this.o;
        int i2 = og0Var.b;
        og0Var.b = i2 + 1;
        ((SparseArray) og0Var.c).put(i2, (zg9) this.c);
        sparseIntArray.put(i, i2);
        ((SparseIntArray) this.b).put(i2, i);
        return i2;
    }

    @Override // defpackage.cf8
    public void g(int i, se8 se8Var, yi7 yi7Var, i78 i78Var, IOException iOException, boolean z) {
        if (z(i, se8Var)) {
            ((jn) this.b).D(yi7Var, F(i78Var, se8Var), iOException, z);
        }
    }

    @Override // defpackage.m7
    public boolean h(n7 n7Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(q(n7Var), new yl8((Context) this.b, (b4e) menuItem));
    }

    @Override // defpackage.m7
    public void i(n7 n7Var) {
        ((ActionMode.Callback) this.a).onDestroyActionMode(q(n7Var));
    }

    public pja j(ge1 ge1Var, JSONObject jSONObject, w2d w2dVar) {
        qb1 qb1Var = (qb1) this.b;
        ac9 ac9VarF = qb1Var.f(jSONObject, ge1Var, "createAddOrUpdateParamsForCalledParticipant", qb1Var.h(w2dVar).a(), true);
        cc9 cc9VarR = x87.r(jSONObject);
        ArrayList arrayListB = x87.B(jSONObject);
        y41 y41VarM = x87.m(jSONObject);
        return new pja(ge1Var, new dr9(14), new nfc(22, ac9VarF), cc9VarR != null ? new nfc(22, cc9VarR) : new dr9(14), new nfc(22, arrayListB), y41VarM != null ? new nfc(22, y41VarM) : new dr9(14), new nfc(22, ((b79) this.c).h(jSONObject, w2dVar)));
    }

    @Override // defpackage.m7
    public boolean k(n7 n7Var, pl8 pl8Var) {
        w3e w3eVarQ = q(n7Var);
        kgd kgdVar = (kgd) this.o;
        Menu km8Var = (Menu) kgdVar.get(pl8Var);
        if (km8Var == null) {
            km8Var = new km8((Context) this.b, pl8Var);
            kgdVar.put(pl8Var, km8Var);
        }
        return ((ActionMode.Callback) this.a).onCreateActionMode(w3eVarQ, km8Var);
    }

    public void l(String str) {
        aec aecVar = (aec) this.a;
        aecVar.b();
        tdc tdcVar = (tdc) this.c;
        yz5 yz5VarF = tdcVar.f();
        if (str == null) {
            yz5VarF.W(1);
        } else {
            yz5VarF.f(1, str);
        }
        aecVar.c();
        try {
            yz5VarF.n();
            aecVar.r();
        } finally {
            aecVar.l();
            tdcVar.u(yz5VarF);
        }
    }

    public synchronized ExecutorService m() {
        try {
            if (((ExecutorService) this.a) == null) {
                this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new pa3(nze.g + " Dispatcher", false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ExecutorService) this.a;
    }

    @Override // defpackage.m7
    public boolean n(n7 n7Var, Menu menu) {
        w3e w3eVarQ = q(n7Var);
        kgd kgdVar = (kgd) this.o;
        Menu km8Var = (Menu) kgdVar.get(menu);
        if (km8Var == null) {
            km8Var = new km8((Context) this.b, (pl8) menu);
            kgdVar.put(menu, km8Var);
        }
        return ((ActionMode.Callback) this.a).onPrepareActionMode(w3eVarQ, km8Var);
    }

    public void o(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        H();
    }

    public void p(w0c w0cVar) {
        w0cVar.a.decrementAndGet();
        o((ArrayDeque) this.c, w0cVar);
    }

    public w3e q(n7 n7Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            w3e w3eVar = (w3e) arrayList.get(i);
            if (w3eVar != null && w3eVar.b == n7Var) {
                return w3eVar;
            }
        }
        w3e w3eVar2 = new w3e((Context) this.b, n7Var);
        arrayList.add(w3eVar2);
        return w3eVar2;
    }

    @Override // defpackage.cf8
    public void r(int i, se8 se8Var, yi7 yi7Var, i78 i78Var) {
        if (z(i, se8Var)) {
            ((jn) this.b).y(yi7Var, F(i78Var, se8Var));
        }
    }

    @Override // defpackage.ho4
    public void s(int i, se8 se8Var, Exception exc) {
        if (z(i, se8Var)) {
            ((fo4) this.c).e(exc);
        }
    }

    @Override // defpackage.cf8
    public void t(int i, se8 se8Var, yi7 yi7Var, i78 i78Var) {
        if (z(i, se8Var)) {
            ((jn) this.b).A(yi7Var, F(i78Var, se8Var));
        }
    }

    @Override // defpackage.ho4
    public void u(int i, se8 se8Var, int i2) {
        if (z(i, se8Var)) {
            ((fo4) this.c).d(i2);
        }
    }

    public Intent v() {
        ArrayList arrayList = (ArrayList) this.o;
        Intent intent = (Intent) this.b;
        if (arrayList == null || arrayList.size() <= 1) {
            intent.setAction("android.intent.action.SEND");
            ArrayList arrayList2 = (ArrayList) this.o;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                intent.removeExtra("android.intent.extra.STREAM");
                intent.setClipData(null);
                intent.setFlags(intent.getFlags() & (-2));
            } else {
                intent.putExtra("android.intent.extra.STREAM", (Parcelable) ((ArrayList) this.o).get(0));
                pa2.B(intent, (ArrayList) this.o);
            }
        } else {
            intent.setAction("android.intent.action.SEND_MULTIPLE");
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", (ArrayList) this.o);
            pa2.B(intent, (ArrayList) this.o);
        }
        return intent;
    }

    public boolean w() {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.a;
            if (i >= arrayList.size()) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    lqe lqeVar = (lqe) arrayList.get(i2);
                    if (lqeVar.b != lqeVar.a.size()) {
                        return false;
                    }
                }
                return true;
            }
            if (((lqe) arrayList.get(i)).b == -1) {
                return false;
            }
            i++;
        }
    }

    @Override // defpackage.cf8
    public void x(int i, se8 se8Var, yi7 yi7Var, i78 i78Var) {
        if (z(i, se8Var)) {
            ((jn) this.b).G(yi7Var, F(i78Var, se8Var));
        }
    }

    @Override // defpackage.ho4
    public void y(int i, se8 se8Var) {
        if (z(i, se8Var)) {
            ((fo4) this.c).c();
        }
    }

    public boolean z(int i, se8 se8Var) {
        se8 se8VarU;
        Object obj = this.a;
        v83 v83Var = (v83) this.o;
        if (se8Var != null) {
            se8VarU = v83Var.u(obj, se8Var);
            if (se8VarU == null) {
                return false;
            }
        } else {
            se8VarU = null;
        }
        int iW = v83Var.w(i, obj);
        jn jnVar = (jn) this.b;
        if (jnVar.b != iW || !oze.a((se8) jnVar.c, se8VarU)) {
            this.b = new jn((CopyOnWriteArrayList) v83Var.c.o, iW, se8VarU);
        }
        fo4 fo4Var = (fo4) this.c;
        if (fo4Var.a == iW && oze.a(fo4Var.b, se8VarU)) {
            return true;
        }
        this.c = new fo4(v83Var.d.c, iW, se8VarU);
        return true;
    }

    public stf(int i) {
        switch (i) {
            case 7:
                this.b = new ArrayDeque();
                this.c = new ArrayDeque();
                this.o = new ArrayDeque();
                break;
            default:
                this.a = ez3.O(3, new p22(17));
                this.b = ez3.O(3, new p22(18));
                this.c = ez3.O(3, new p22(19));
                this.o = ez3.O(3, new p22(20));
                break;
        }
    }

    public stf(nxc nxcVar) {
        ArrayList arrayList;
        GifImage gifImage = (GifImage) nxcVar.b;
        gifImage.getClass();
        this.a = gifImage;
        this.c = e13.o((e13) nxcVar.c);
        ArrayList arrayList2 = (ArrayList) nxcVar.o;
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(e13.o((e13) it.next()));
            }
            arrayList = arrayList3;
        }
        this.o = arrayList;
        this.b = (String) nxcVar.a;
    }

    public stf(Cipher cipher) {
        this.a = null;
        this.b = cipher;
        this.c = null;
        this.o = null;
    }

    public stf(Context context) {
        Activity activity;
        context.getClass();
        this.a = context;
        Intent action = new Intent().setAction("android.intent.action.SEND");
        this.b = action;
        action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
        action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
        action.addFlags(524288);
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity != null) {
            ComponentName componentName = activity.getComponentName();
            ((Intent) this.b).putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
            ((Intent) this.b).putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
        }
    }
}
