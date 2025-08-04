package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import androidx.camera.video.internal.encoder.EncodeException;
import androidx.media3.exoplayer.source.UnrecognizedInputFormatException;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class ul7 implements d4f, lj7, g73, of3, ys, ktc, ix4, h1e, c1g {
    public Object a;
    public Object b;
    public Object c;
    public static final sz0 o = new sz0(-9223372036854775807L, 0, 5, false);
    public static final sz0 X = new sz0(-9223372036854775807L, 2, 5, false);
    public static final sz0 Y = new sz0(-9223372036854775807L, 3, 5, false);

    public /* synthetic */ ul7(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public boolean A() {
        return ((ej7) this.b) != null;
    }

    public String B() {
        if (!x()) {
            throw new NoSuchElementException();
        }
        String str = (String) this.a;
        this.a = null;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [hw4] */
    public dgd C(JSONObject jSONObject) {
        try {
            ?? arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rooms");
            if (jSONArrayOptJSONArray == null) {
                arrayList = hw4.a;
            } else {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    cgd cgdVarK = jSONObjectOptJSONObject != null ? ((oz2) this.c).k(jSONObjectOptJSONObject) : null;
                    if (cgdVarK != null) {
                        arrayList.add(cgdVarK);
                    }
                }
            }
            ((jk9) this.b).getClass();
            return new dgd(jk9.q(jSONObject), arrayList);
        } catch (JSONException e) {
            ((xwb) this.a).logException("SessionRoomsParser", "Can't parse rooms state", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList D(java.util.List r21) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul7.D(java.util.List):java.util.ArrayList");
    }

    public void E(ij7 ij7Var) {
        ej7 ej7Var = (ej7) this.b;
        if (ej7Var != null) {
            ej7Var.a(true);
        }
        ExecutorService executorService = (ExecutorService) this.a;
        if (ij7Var != null) {
            executorService.execute(new vp6(8, ij7Var));
        }
        executorService.shutdown();
    }

    public long F(gj7 gj7Var, dj7 dj7Var, int i) {
        Looper looperMyLooper = Looper.myLooper();
        oyb.l(looperMyLooper);
        this.c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ej7 ej7Var = new ej7(this, looperMyLooper, gj7Var, dj7Var, i, jElapsedRealtime, 1);
        oyb.k(((ej7) this.b) == null);
        this.b = ej7Var;
        ej7Var.o = null;
        ((ExecutorService) this.a).execute(ej7Var);
        return jElapsedRealtime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Type inference failed for: r0v0, types: [fn6] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.graphics.Point] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.graphics.Point] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // defpackage.d4f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            java.lang.Object r12 = r11.b
            java.lang.String r12 = (java.lang.String) r12
            fn6 r0 = defpackage.udd.e
            r1 = 0
            if (r0 != 0) goto La
            goto L1f
        La:
            boolean r2 = r0.c()
            if (r2 == 0) goto L1f
            tn7 r2 = defpackage.tn7.X
            java.lang.Object r3 = r11.a
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "Fetch video. Local fetcher, path "
            java.lang.String r3 = defpackage.rf0.h(r4, r3)
            r0.d(r2, r12, r3, r1)
        L1f:
            r2 = 0
            android.media.MediaMetadataRetriever r12 = new android.media.MediaMetadataRetriever     // Catch: java.lang.Throwable -> L51
            r12.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.Object r0 = r11.c     // Catch: java.lang.Throwable -> L47
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L47
            java.lang.Object r4 = r11.a     // Catch: java.lang.Throwable -> L47
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L47
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: java.lang.Throwable -> L47
            r12.setDataSource(r0, r4)     // Catch: java.lang.Throwable -> L47
            android.graphics.Point r0 = defpackage.x87.W(r12)     // Catch: java.lang.Throwable -> L47
            int r2 = defpackage.x87.T(r12)     // Catch: java.lang.Throwable -> L45
            long r2 = (long) r2
            defpackage.d8.f(r12, r1)     // Catch: java.lang.Throwable -> L42
            goto L6c
        L42:
            r12 = move-exception
            r1 = r0
            goto L52
        L45:
            r1 = move-exception
            goto L4b
        L47:
            r0 = move-exception
            r10 = r1
            r1 = r0
            r0 = r10
        L4b:
            throw r1     // Catch: java.lang.Throwable -> L4c
        L4c:
            r4 = move-exception
            defpackage.d8.f(r12, r1)     // Catch: java.lang.Throwable -> L42
            throw r4     // Catch: java.lang.Throwable -> L42
        L51:
            r12 = move-exception
        L52:
            java.lang.Object r0 = r11.b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r4 = r11.a
            java.lang.String r4 = (java.lang.String) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Can't get video params for path "
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            defpackage.udd.s(r0, r4, r12)
            r0 = r1
        L6c:
            wb5 r12 = new wb5
            java.lang.Object r11 = r11.a
            r9 = r11
            java.lang.String r9 = (java.lang.String) r9
            r11 = 0
            if (r0 == 0) goto L7a
            int r1 = r0.x
            r6 = r1
            goto L7b
        L7a:
            r6 = r11
        L7b:
            if (r0 == 0) goto L7f
            int r11 = r0.y
        L7f:
            r7 = r11
            int r8 = (int) r2
            r5 = 3
            r4 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            yb5 r11 = new yb5
            java.util.List r12 = java.util.Collections.singletonList(r12)
            r11.<init>(r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul7.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        udd.q(ck4.i, "MsgGetCmd success");
        ((ck4) this.a).c((i22) this.b, (nzc) this.c);
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        if (((AtomicBoolean) this.b).compareAndSet(false, true)) {
            ((n83) this.a).f();
            ((g73) this.c).b();
        }
    }

    @Override // defpackage.lj7
    public void c() {
        IOException iOException;
        IOException iOException2 = (IOException) this.c;
        if (iOException2 != null) {
            throw iOException2;
        }
        ej7 ej7Var = (ej7) this.b;
        if (ej7Var != null && (iOException = ej7Var.o) != null && ej7Var.X > ej7Var.b) {
            throw iOException;
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public void d(xi4 xi4Var) {
        ((n83) this.a).a(xi4Var);
    }

    @Override // defpackage.ktc
    public void e(cke ckeVar, i75 i75Var, pse pseVar) {
        this.b = ckeVar;
        pseVar.a();
        pseVar.b();
        bpe bpeVarMo130B = i75Var.mo130B(pseVar.e, 5);
        this.c = bpeVarMo130B;
        bpeVarMo130B.e((xu5) this.a);
    }

    @Override // defpackage.ktc
    public void f(ija ijaVar) {
        long jD;
        long j;
        oyb.l((cke) this.b);
        int i = oze.a;
        cke ckeVar = (cke) this.b;
        synchronized (ckeVar) {
            try {
                long j2 = ckeVar.c;
                jD = j2 != -9223372036854775807L ? j2 + ckeVar.b : ckeVar.d();
            } finally {
            }
        }
        cke ckeVar2 = (cke) this.b;
        synchronized (ckeVar2) {
            j = ckeVar2.b;
        }
        if (jD == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        xu5 xu5Var = (xu5) this.a;
        if (j != xu5Var.s) {
            uu5 uu5VarA = xu5Var.a();
            uu5VarA.r = j;
            xu5 xu5Var2 = new xu5(uu5VarA);
            this.a = xu5Var2;
            ((bpe) this.c).e(xu5Var2);
        }
        int iA = ijaVar.a();
        ((bpe) this.c).b(ijaVar, iA, 0);
        ((bpe) this.c).a(jD, 1, iA, 0, null);
    }

    @Override // defpackage.ix4
    public void g(EncodeException encodeException) {
        ((sn1) this.a).d(encodeException);
    }

    @Override // defpackage.h1e, defpackage.g1e
    public int h(long j) {
        long[] jArr = (long[]) this.c;
        int iB = oze.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // defpackage.ix4
    public void i() {
        ((sn1) this.a).b(null);
    }

    public void j(Collection collection) {
        if (collection == null) {
            throw new IllegalArgumentException("filters must not be null");
        }
        if (collection.isEmpty()) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            IntentFilter intentFilter = (IntentFilter) it.next();
            if (intentFilter != null) {
                if (((ArrayList) this.c) == null) {
                    this.c = new ArrayList();
                }
                if (!((ArrayList) this.c).contains(intentFilter)) {
                    ((ArrayList) this.c).add(intentFilter);
                }
            }
        }
    }

    @Override // defpackage.h1e, defpackage.g1e
    public long k(int i) {
        oyb.d(i >= 0);
        long[] jArr = (long[]) this.c;
        oyb.d(i < jArr.length);
        return jArr[i];
    }

    @Override // defpackage.ys
    public at l(gs4 gs4Var, Looper looper, zs zsVar, s93 s93Var) {
        t74 t74Var = new t74();
        if (gs4Var.d) {
            synchronized (t74Var) {
                t74Var.c = 4;
            }
        }
        return new ci9((Context) this.c, gs4Var, new n94((Context) this.c, t74Var), (i6g) ((k13) this.a), s93Var.b, looper, zsVar, (z7e) this.b);
    }

    @Override // defpackage.ix4
    public void m(xw4 xw4Var) throws Exception {
        y5c y5cVar = (y5c) this.c;
        MediaMuxer mediaMuxer = y5cVar.C;
        na0 na0Var = (na0) this.b;
        if (mediaMuxer != null) {
            try {
                y5cVar.K(xw4Var, na0Var);
                xw4Var.close();
                return;
            } catch (Throwable th) {
                try {
                    xw4Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (y5cVar.r) {
            xw4Var.close();
            return;
        }
        xw4 xw4Var2 = y5cVar.U;
        if (xw4Var2 != null) {
            xw4Var2.close();
            y5cVar.U = null;
        }
        if (!xw4Var.I()) {
            xx4 xx4Var = (xx4) y5cVar.F;
            xx4Var.h.execute(new lx4(xx4Var, 3));
            xw4Var.close();
        } else {
            y5cVar.U = xw4Var;
            if (y5cVar.n() && y5cVar.V.g()) {
                return;
            }
            y5cVar.C(na0Var);
        }
    }

    @Override // defpackage.c1g
    public Object n() {
        Object objN = ((c1g) this.a).n();
        Context context = (Context) ((t4g) ((c1g) this.c)).a.a;
        if (context != null) {
            return new y3g((y5g) objN, context);
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public ta8 o() {
        ArrayList<? extends Parcelable> arrayList = (ArrayList) this.c;
        Bundle bundle = (Bundle) this.a;
        if (arrayList != null) {
            bundle.putParcelableArrayList("controlFilters", arrayList);
        }
        ArrayList<String> arrayList2 = (ArrayList) this.b;
        if (arrayList2 != null) {
            bundle.putStringArrayList("groupMemberIds", arrayList2);
        }
        return new ta8(bundle);
    }

    @Override // defpackage.g73, defpackage.zhd
    public void onError(Throwable th) {
        if (!((AtomicBoolean) this.b).compareAndSet(false, true)) {
            xs7.F(th);
        } else {
            ((n83) this.a).f();
            ((g73) this.c).onError(th);
        }
    }

    @Override // defpackage.ix4
    public void p(r34 r34Var) {
        ((y5c) this.c).G = r34Var;
    }

    @Override // defpackage.h1e, defpackage.g1e
    public List q(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            List list = (List) this.a;
            if (i2 >= list.size()) {
                break;
            }
            int i3 = i2 * 2;
            long[] jArr = (long[]) this.b;
            if (jArr[i3] <= j && j < jArr[i3 + 1]) {
                jqf jqfVar = (jqf) list.get(i2);
                uw3 uw3Var = jqfVar.a;
                if (uw3Var.e == -3.4028235E38f) {
                    arrayList2.add(jqfVar);
                } else {
                    arrayList.add(uw3Var);
                }
            }
            i2++;
        }
        Collections.sort(arrayList2, new yqf(0));
        while (i < arrayList2.size()) {
            uw3 uw3Var2 = ((jqf) arrayList2.get(i)).a;
            arrayList.add(new uw3(uw3Var2.a, uw3Var2.b, uw3Var2.c, uw3Var2.d, (-1) - i, 1, uw3Var2.g, uw3Var2.h, uw3Var2.i, uw3Var2.n, uw3Var2.o, uw3Var2.j, uw3Var2.k, uw3Var2.l, uw3Var2.m, uw3Var2.p, uw3Var2.q));
            i++;
            arrayList2 = arrayList2;
        }
        return arrayList;
    }

    public String r(int i, long j, long j2, String str) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            List list = (List) this.b;
            int size = list.size();
            List list2 = (List) this.a;
            if (i2 >= size) {
                sb.append((String) list2.get(list.size()));
                return sb.toString();
            }
            sb.append((String) list2.get(i2));
            if (((Integer) list.get(i2)).intValue() == 1) {
                sb.append(str);
            } else {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                List list3 = (List) this.c;
                if (iIntValue == 2) {
                    sb.append(String.format(Locale.US, (String) list3.get(i2), Long.valueOf(j)));
                } else if (((Integer) list.get(i2)).intValue() == 3) {
                    sb.append(String.format(Locale.US, (String) list3.get(i2), Integer.valueOf(i)));
                } else if (((Integer) list.get(i2)).intValue() == 4) {
                    sb.append(String.format(Locale.US, (String) list3.get(i2), Long.valueOf(j2)));
                }
            }
            i2++;
        }
    }

    public void s() {
        ej7 ej7Var = (ej7) this.b;
        oyb.l(ej7Var);
        ej7Var.a(false);
    }

    public pda t(String str) {
        return (pda) ((ConcurrentHashMap) ((t97) this.c).getValue()).computeIfAbsent(str, new di(18, new lxc(this, str, 6)));
    }

    @Override // defpackage.h1e, defpackage.g1e
    public int u() {
        return ((long[]) this.c).length;
    }

    public long v() {
        r74 r74Var = (r74) this.c;
        if (r74Var != null) {
            return r74Var.o;
        }
        return -1L;
    }

    public boolean w() {
        return ((IOException) this.c) != null;
    }

    public boolean x() throws IOException {
        String strTrim;
        if (((String) this.a) != null) {
            return true;
        }
        Queue queue = (Queue) this.c;
        if (!queue.isEmpty()) {
            String str = (String) queue.poll();
            str.getClass();
            this.a = str;
            return true;
        }
        do {
            String line = ((BufferedReader) this.b).readLine();
            this.a = line;
            if (line == null) {
                return false;
            }
            strTrim = line.trim();
            this.a = strTrim;
        } while (strTrim.isEmpty());
        return true;
    }

    public SpannableStringBuilder y(String str, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (charSequence != null && str != null) {
            t97 t97Var = (t97) this.b;
            for (fsc fscVar : ((gsc) t97Var.getValue()).d(charSequence.toString(), ((gsc) t97Var.getValue()).e(charSequence.toString(), str))) {
                spannableStringBuilder.setSpan(new whe(km4.y0.n((Context) this.c).g(), new u1c(18)), fscVar.a, fscVar.b, 17);
            }
        }
        return spannableStringBuilder;
    }

    public void z(qz3 qz3Var, Uri uri, Map map, long j, long j2, i75 i75Var) throws UnrecognizedInputFormatException {
        boolean z;
        boolean z2 = true;
        r74 r74Var = new r74(qz3Var, j, j2);
        this.c = r74Var;
        if (((e75) this.b) != null) {
            return;
        }
        e75[] e75VarArrB = ((k75) this.a).b(uri, map);
        int length = e75VarArrB.length;
        po5 po5Var = ws6.b;
        ete.l(length, "expectedSize");
        ts6 ts6Var = new ts6(length);
        if (e75VarArrB.length == 1) {
            this.b = e75VarArrB[0];
        } else {
            int length2 = e75VarArrB.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                e75 e75Var = e75VarArrB[i];
                try {
                } catch (EOFException unused) {
                    z = ((e75) this.b) != null || r74Var.o == j;
                } catch (Throwable th) {
                    if (((e75) this.b) == null && r74Var.o != j) {
                        z2 = false;
                    }
                    oyb.k(z2);
                    r74Var.Y = 0;
                    throw th;
                }
                if (e75Var.n(r74Var)) {
                    this.b = e75Var;
                    r74Var.Y = 0;
                    break;
                } else {
                    ts6Var.e(e75Var.o());
                    z = ((e75) this.b) != null || r74Var.o == j;
                    oyb.k(z);
                    r74Var.Y = 0;
                    i++;
                }
            }
            if (((e75) this.b) == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                o15 o15Var = new o15(", ", 1);
                Iterator it = jjd.S(new ak0(5), ws6.k(e75VarArrB)).iterator();
                StringBuilder sb2 = new StringBuilder();
                o15Var.a(sb2, it);
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String string = sb.toString();
                uri.getClass();
                e8c e8cVarJ = ts6Var.j();
                UnrecognizedInputFormatException unrecognizedInputFormatException = new UnrecognizedInputFormatException(string, null, false, 1);
                ws6.j(e8cVarJ);
                throw unrecognizedInputFormatException;
            }
        }
        ((e75) this.b).S(i75Var);
    }

    public /* synthetic */ ul7(boolean z, Object obj, Object obj2, Object obj3) {
        this.c = obj;
        this.a = obj2;
        this.b = obj3;
    }

    public ul7(String str, int i) {
        switch (i) {
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                uu5 uu5Var = new uu5();
                uu5Var.m = c49.l(str);
                this.a = new xu5(uu5Var);
                break;
            default:
                String strConcat = "ExoPlayer:Loader:".concat(str);
                int i2 = oze.a;
                this.a = Executors.newSingleThreadExecutor(new v93(2, strConcat));
                break;
        }
    }

    public ul7(String str, String str2) {
        Bundle bundle = new Bundle();
        this.a = bundle;
        if (str != null) {
            bundle.putString("id", str);
            if (str2 != null) {
                bundle.putString("name", str2);
                return;
            }
            throw new NullPointerException("name must not be null");
        }
        throw new NullPointerException("id must not be null");
    }

    public ul7(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
