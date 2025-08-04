package defpackage;

import android.util.SparseIntArray;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.MediaStreamTrack;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.messages.video.fetcher.FetcherException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class s5c implements i36, iae, j26, nn1, hx9 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public /* synthetic */ s5c(int i, boolean z) {
        this.a = i;
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        hx4 hx4Var;
        hx4 hx4Var2 = (hx4) obj;
        Objects.toString(hx4Var2);
        if (hx4Var2 == null) {
            return;
        }
        y5c y5cVar = (y5c) this.c;
        ScheduledFuture scheduledFuture = y5cVar.Y;
        if (scheduledFuture != null && scheduledFuture.cancel(false) && (hx4Var = y5cVar.F) != null && hx4Var == hx4Var2) {
            y5c.r(hx4Var);
        }
        y5cVar.b0 = (vj4) this.b;
        y5cVar.A(null);
        y5cVar.v(y5cVar.o());
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        return kd8.l((kd8) this.b, (dh2) obj, (String) this.c);
    }

    public void b() {
        int[] iArr = (int[]) this.b;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.c = null;
    }

    @Override // defpackage.iae
    public void c(lbe lbeVar) {
        x2c x2cVar;
        int iIndexOf;
        int iIndexOf2;
        int i = 17;
        int i2 = 27;
        int i3 = 3;
        int i4 = 28;
        int i5 = 20;
        int i6 = 2;
        int i7 = 0;
        int i8 = 1;
        kia kiaVar = (kia) this.b;
        short s = kiaVar.d;
        jk9 jk9Var = dfa.c;
        s1d s1dVar = (s1d) this.c;
        if (s == 1) {
            bce bceVar = (bce) s1dVar.b.t;
            bceVar.getClass();
            udd.q("bce", "onPing");
            qbe qbeVar = bceVar.o;
            if (qbeVar != null) {
                ((dce) ((ybe) qbeVar).B0.getValue()).h();
            }
            u1d.b(s1dVar.b, new kia((byte) 1, kiaVar.c, kiaVar.d, kia.h, 0));
            return;
        }
        if (s == 2) {
            bce bceVar2 = (bce) s1dVar.b.t;
            bceVar2.getClass();
            bceVar2.a(new ace(bceVar2, i8, (q14) lbeVar));
            return;
        }
        if (s == 20) {
            bce bceVar3 = (bce) s1dVar.b.t;
            if (bceVar3.o != null) {
                udd.q("bce", "onLogout");
                ((ExecutorService) ((ybe) bceVar3.o).C0.getValue()).execute(new pzb(i4, bceVar3));
                return;
            }
            return;
        }
        if (s == 3) {
            boolean z = lbeVar == lbe.b;
            wl9 wl9Var = s1dVar.b.t;
            if (z) {
                x2cVar = new x2c();
                x2cVar.o = true;
            } else {
                x2cVar = (x2c) lbeVar;
            }
            bce bceVar4 = (bce) wl9Var;
            bceVar4.getClass();
            String strSubstring = null;
            udd.p("bce", "onReconnect: host=%s port=%s", (r1g.p(x2cVar.c) || (iIndexOf2 = x2cVar.c.indexOf(":")) <= 0) ? null : x2cVar.c.substring(0, iIndexOf2), x2cVar.c());
            if (!r1g.p(x2cVar.c)) {
                j2b j2bVar = (j2b) bceVar4.a;
                i03 i03Var = j2bVar.a;
                if (!r1g.p(x2cVar.c) && (iIndexOf = x2cVar.c.indexOf(":")) > 0) {
                    strSubstring = x2cVar.c.substring(0, iIndexOf);
                }
                i03Var.l("server.host", strSubstring);
                j2bVar.a.l("server.port", x2cVar.c());
                j2bVar.a.i("server.useTls", x2cVar.o);
            }
            ybe ybeVar = (ybe) bceVar4.o;
            ybeVar.getClass();
            udd.q(ybe.F0, "restart");
            u1d u1dVar = (u1d) ((dce) ybeVar.B0.getValue()).Z.get();
            if (u1dVar != null) {
                u1dVar.n(false);
            }
            ((ExecutorService) ybeVar.D0.getValue()).execute(new pzb(i2, ybeVar));
            return;
        }
        dfa dfaVar = dfa.K1;
        if (s == dfaVar.a) {
            ypc ypcVar = s1dVar.b.n;
            ypcVar.getClass();
            if (((i03) ((f03) ypcVar.a.c(f03.class))).E()) {
                return;
            }
            cm9 cm9Var = (cm9) lbeVar;
            u1d u1dVar2 = s1dVar.b;
            bm9 bm9Var = new bm9(dfaVar, i7);
            bm9Var.n(cm9Var.c, ApiProtocol.PARAM_CHAT_ID);
            ym8 ym8Var = cm9Var.X;
            bm9Var.n(ym8Var.a, "messageId");
            if (ym8Var.y0 == vs8.GROUP) {
                bm9Var.s("chatType", "GROUP_CHAT");
            }
            u1d.b(u1dVar2, kia.a(bm9Var, (byte) 1, kiaVar.c));
            bce bceVar5 = (bce) s1dVar.b.t;
            bceVar5.getClass();
            bceVar5.a(new sz(bceVar5, i2, cm9Var));
            return;
        }
        if (s == dfa.M1.a) {
            bce bceVar6 = (bce) s1dVar.b.t;
            bceVar6.getClass();
            bceVar6.a(new sz(bceVar6, 25, (zl9) lbeVar));
            ((dce) ((ybe) bceVar6.o).B0.getValue()).h();
            return;
        }
        if (s == dfa.L1.a) {
            bce bceVar7 = (bce) s1dVar.b.t;
            bceVar7.getClass();
            bceVar7.a(new sz(bceVar7, 21, (tm9) lbeVar));
            return;
        }
        if (s == dfa.O1.a) {
            bce bceVar8 = (bce) s1dVar.b.t;
            bceVar8.getClass();
            bceVar8.a(new sz(bceVar8, i4, (sm9) lbeVar));
            return;
        }
        if (s == dfa.N1.a) {
            bce bceVar9 = (bce) s1dVar.b.t;
            bceVar9.getClass();
            bceVar9.a(new sz(bceVar9, 16, (ql9) lbeVar));
            return;
        }
        if (s == dfa.P1.a) {
            bce bceVar10 = (bce) s1dVar.b.t;
            bceVar10.getClass();
            bceVar10.a(new sz(bceVar10, i, (ol9) lbeVar));
            return;
        }
        if (s == dfa.Q1.a) {
            bce bceVar11 = (bce) s1dVar.b.t;
            bceVar11.getClass();
            bceVar11.a(new sz(bceVar11, i5, (ml9) lbeVar));
            return;
        }
        if (s == dfa.R1.a) {
            bce bceVar12 = (bce) s1dVar.b.t;
            bceVar12.getClass();
            bceVar12.a(new sz(bceVar12, 26, (il9) lbeVar));
            return;
        }
        if (s == dfa.S1.a) {
            jl9 jl9Var = (jl9) lbeVar;
            bce bceVar13 = (bce) s1dVar.b.t;
            if (((h0a) bceVar13.j.getValue()).a()) {
                return;
            }
            bceVar13.a(new ace(bceVar13, i6, new df1(jl9Var.X, jl9Var.Y, jl9Var.c, "", "", jl9Var.x0 == 3, jl9Var.o)));
            return;
        }
        if (s == dfa.T1.a) {
            bce bceVar14 = (bce) s1dVar.b.t;
            bceVar14.getClass();
            bceVar14.a(new sz(bceVar14, 22, (rl9) lbeVar));
            return;
        }
        if (s == dfa.U1.a) {
            bce bceVar15 = (bce) s1dVar.b.t;
            bceVar15.getClass();
            bceVar15.a(new ace(bceVar15, i3, (nm9) lbeVar));
            return;
        }
        if (s == dfa.V1.a) {
            bce bceVar16 = (bce) s1dVar.b.t;
            bceVar16.getClass();
            bceVar16.a(new sz(bceVar16, 18, (lm9) lbeVar));
            return;
        }
        if (s == dfa.W1.a) {
            bce bceVar17 = (bce) s1dVar.b.t;
            bceVar17.getClass();
            bceVar17.a(new sz(bceVar17, 29, (pm9) lbeVar));
            return;
        }
        if (s == dfa.X1.a) {
            bce bceVar18 = (bce) s1dVar.b.t;
            bceVar18.getClass();
            bceVar18.a(new sz(bceVar18, 14, (rm9) lbeVar));
            return;
        }
        if (s == dfa.Y1.a) {
            bce bceVar19 = (bce) s1dVar.b.t;
            bceVar19.getClass();
            bceVar19.a(new sz(bceVar19, 23, (kl9) lbeVar));
            return;
        }
        if (s == dfa.c2.a) {
            bce bceVar20 = (bce) s1dVar.b.t;
            bceVar20.getClass();
            bceVar20.a(new f5(i, bceVar20));
            return;
        }
        if (s == dfa.b2.a) {
            bce bceVar21 = (bce) s1dVar.b.t;
            bceVar21.getClass();
            bceVar21.a(new sz(bceVar21, 15, (xl9) lbeVar));
            return;
        }
        if (s == dfa.d2.a) {
            bce bceVar22 = (bce) s1dVar.b.t;
            bceVar22.getClass();
            bceVar22.a(new sz(bceVar22, 24, (hl9) lbeVar));
            return;
        }
        if (s == dfa.e2.a) {
            bce bceVar23 = (bce) s1dVar.b.t;
            bceVar23.getClass();
            bceVar23.a(new ace(bceVar23, i7, (tl9) lbeVar));
            return;
        }
        if (s == dfa.f2.a) {
            bce bceVar24 = (bce) s1dVar.b.t;
            bceVar24.getClass();
            bceVar24.a(new sz(bceVar24, 19, (ul9) lbeVar));
        } else if (s == dfa.k2.a) {
            bce bceVar25 = (bce) s1dVar.b.t;
            bceVar25.getClass();
            bceVar25.a(new ace(bceVar25, 4, (fm9) lbeVar));
        } else {
            dfa.c.getClass();
            String strConcat = "Illegal state in handleNotif, unknown opcode ".concat(jk9.l(s));
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(strConcat);
            udd.s(s1dVar.b.a, strConcat, illegalArgumentException);
            s1dVar.b.l(illegalArgumentException);
        }
    }

    @Override // defpackage.iae
    public void d(uae uaeVar) {
        IllegalStateException illegalStateException = new IllegalStateException("illegal state in handleNotif, onFail", uaeVar.X);
        s1d s1dVar = (s1d) this.c;
        udd.s(s1dVar.b.a, "illegal state in handleNotif, onFail", illegalStateException);
        s1dVar.b.l(illegalStateException);
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        Objects.toString(th);
    }

    @Override // defpackage.iae
    public long f() {
        return 0L;
    }

    public void g(int i) {
        int[] iArr = (int[]) this.b;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.b = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.b = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.b;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int h(int r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.b
            int[] r0 = (int[]) r0
            r1 = -1
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r0.length
            if (r6 < r0) goto Lc
            return r1
        Lc:
            java.lang.Object r0 = r5.c
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L14
        L12:
            r0 = r1
            goto L6f
        L14:
            r2 = 0
            if (r0 != 0) goto L18
            goto L33
        L18:
            int r0 = r0.size()
            int r0 = r0 + (-1)
        L1e:
            if (r0 < 0) goto L33
            java.lang.Object r3 = r5.c
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r3 = r3.get(r0)
            jod r3 = (defpackage.jod) r3
            int r4 = r3.a
            if (r4 != r6) goto L30
            r2 = r3
            goto L33
        L30:
            int r0 = r0 + (-1)
            goto L1e
        L33:
            if (r2 == 0) goto L3c
            java.lang.Object r0 = r5.c
            java.util.List r0 = (java.util.List) r0
            r0.remove(r2)
        L3c:
            java.lang.Object r0 = r5.c
            java.util.List r0 = (java.util.List) r0
            int r0 = r0.size()
            r2 = 0
        L45:
            if (r2 >= r0) goto L59
            java.lang.Object r3 = r5.c
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r3 = r3.get(r2)
            jod r3 = (defpackage.jod) r3
            int r3 = r3.a
            if (r3 < r6) goto L56
            goto L5a
        L56:
            int r2 = r2 + 1
            goto L45
        L59:
            r2 = r1
        L5a:
            if (r2 == r1) goto L12
            java.lang.Object r0 = r5.c
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r0.get(r2)
            jod r0 = (defpackage.jod) r0
            java.lang.Object r3 = r5.c
            java.util.List r3 = (java.util.List) r3
            r3.remove(r2)
            int r0 = r0.a
        L6f:
            if (r0 != r1) goto L7f
            java.lang.Object r0 = r5.b
            int[] r0 = (int[]) r0
            int r2 = r0.length
            java.util.Arrays.fill(r0, r6, r2, r1)
            java.lang.Object r5 = r5.b
            int[] r5 = (int[]) r5
            int r5 = r5.length
            return r5
        L7f:
            int r0 = r0 + 1
            java.lang.Object r2 = r5.b
            int[] r2 = (int[]) r2
            int r2 = r2.length
            int r0 = java.lang.Math.min(r0, r2)
            java.lang.Object r5 = r5.b
            int[] r5 = (int[]) r5
            java.util.Arrays.fill(r5, r6, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s5c.h(int):int");
    }

    public void i(int i, int i2) {
        int[] iArr = (int[]) this.b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        g(i3);
        int[] iArr2 = (int[]) this.b;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.b, i, i3, -1);
        List list = (List) this.c;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            jod jodVar = (jod) ((List) this.c).get(size);
            int i4 = jodVar.a;
            if (i4 >= i) {
                jodVar.a = i4 + i2;
            }
        }
    }

    @Override // defpackage.nn1
    public void j(y0c y0cVar, xbc xbcVar) throws NumberFormatException {
        int i;
        boolean zM = xbcVar.m();
        f2b f2bVar = (f2b) this.b;
        if (!zM) {
            ((cqc) this.c).getClass();
            int i2 = xbcVar.o;
            if (i2 == 403) {
                new IOException("Video has restricted playback");
            } else if (i2 != 404) {
                new IOException("An unknown error occurred");
            } else {
                new IOException("Video could not be found");
            }
            f2bVar.j();
            return;
        }
        String strU = xbcVar.Z.U();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(strU);
            JSONObject jSONObject2 = jSONObject.getJSONObject(MediaStreamTrack.VIDEO_TRACK_KIND);
            jSONObject2.getLong("duration");
            jSONObject2.getString("title");
            JSONObject jSONObject3 = jSONObject2.getJSONObject("owner");
            jSONObject3.optString("account_type");
            jSONObject3.optString("name");
            jSONObject3.optString("img");
            jSONObject3.optString("img_2x");
            jSONObject3.optString("url");
            jSONObject3.optLong("id");
            JSONObject jSONObject4 = jSONObject2.getJSONObject("thumbs");
            Iterator<String> itKeys = jSONObject4.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map2.put(next, jSONObject4.getString(next));
            }
            JSONArray jSONArray = jSONObject.getJSONObject("request").getJSONObject("files").getJSONArray("progressive");
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObject5 = jSONArray.getJSONObject(i3);
                map.put(jSONObject5.getString("quality"), jSONObject5.getString("url"));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        ihd ihdVar = (ihd) ((nhd) f2bVar.b);
        if (ihdVar.h()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            try {
                i = Integer.parseInt(str.replace("p", ""));
            } catch (Exception e2) {
                udd.s("xcf", "failed to parse quality string: " + str, e2);
                i = 0;
            }
            arrayList.add(new vb5(3, -1, i, 0, (String) entry.getValue()));
        }
        if (arrayList.isEmpty()) {
            ihdVar.onError(new FetcherException(4, "No supported quality"));
        }
        ((xcf) f2bVar.c).getClass();
        ihdVar.a(new xb5("Vimeo", arrayList));
    }

    public void k(int i, int i2) {
        int[] iArr = (int[]) this.b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        g(i3);
        int[] iArr2 = (int[]) this.b;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.b;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        List list = (List) this.c;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            jod jodVar = (jod) ((List) this.c).get(size);
            int i4 = jodVar.a;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((List) this.c).remove(size);
                } else {
                    jodVar.a = i4 - i2;
                }
            }
        }
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        r6g r6gVar = (r6g) this.b;
        vde vdeVar = (vde) this.c;
        synchronized (r6gVar.f) {
            r6gVar.e.remove(vdeVar);
        }
    }

    public void m(JSONObject jSONObject) throws NumberFormatException {
        qec qecVar;
        f2b f2bVar = (f2b) this.c;
        f2bVar.getClass();
        try {
            ge1 ge1VarA = ge1.a(jSONObject.getString("initiatorId"));
            String strX = r1g.x(jSONObject, "sharedUrl");
            ((jk9) f2bVar.c).getClass();
            qecVar = new qec(ge1VarA, strX, jk9.q(jSONObject));
        } catch (JSONException e) {
            ((xwb) f2bVar.b).logException("UrlSharingParser", "Can't parse url sharing", e);
            qecVar = null;
        }
        if (qecVar == null) {
            return;
        }
        String str = qecVar.b;
        ((kye) this.b).onUrlSharingInfoUpdated(new tl1(qecVar.c, str != null ? new egd(qecVar.a, str) : null));
    }

    @Override // defpackage.nn1
    public void r(y0c y0cVar, IOException iOException) {
        ((f2b) this.b).j();
    }

    public String toString() {
        switch (this.a) {
            case 11:
                return "Bounds{lower=" + ((qy6) this.b) + " upper=" + ((qy6) this.c) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ s5c(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ s5c(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public s5c(int i) {
        this.a = i;
        switch (i) {
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ma6 ma6Var = ma6.d;
                this.b = new SparseIntArray();
                this.c = ma6Var;
                break;
            default:
                this.b = new ConcurrentHashMap();
                this.c = new ReferenceQueue();
                break;
        }
    }

    public s5c(String str) {
        this.a = 6;
        this.b = str;
        CharsetDecoder charsetDecoderNewDecoder = StandardCharsets.UTF_8.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        this.c = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    public s5c(ryc rycVar) {
        this.a = 9;
        this.b = rycVar;
        this.c = new AtomicInteger(0);
    }

    public s5c(WindowInsetsAnimation.Bounds bounds) {
        this.a = 11;
        this.b = qy6.c(bounds.getLowerBound());
        this.c = qy6.c(bounds.getUpperBound());
    }
}
