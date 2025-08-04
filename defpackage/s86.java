package defpackage;

import android.util.Range;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;

/* loaded from: classes2.dex */
public final class s86 implements h25 {
    public static int Y;
    public Object a;
    public Object o;
    public Object X = new LinkedHashMap();
    public Object b = HttpGet.METHOD_NAME;
    public Object c = new xe6(0);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e(defpackage.s86 r4, long r5, java.util.List r7, kotlin.coroutines.Continuation r8) {
        /*
            r4.getClass()
            boolean r0 = r8 instanceof defpackage.q86
            if (r0 == 0) goto L16
            r0 = r8
            q86 r0 = (defpackage.q86) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.Y = r1
            goto L1b
        L16:
            q86 r0 = new q86
            r0.<init>(r4, r8)
        L1b:
            java.lang.Object r8 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            defpackage.wx3.H(r8)
            goto L4d
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            defpackage.wx3.H(r8)
            java.lang.Object r4 = r4.c
            t97 r4 = (defpackage.t97) r4
            java.lang.Object r4 = r4.getValue()
            sce r4 = (defpackage.sce) r4
            pn2 r8 = new pn2
            r8.<init>(r5, r7)
            r0.Y = r3
            java.lang.Object r8 = r4.e(r8, r0)
            if (r8 != r1) goto L4d
            goto L51
        L4d:
            r89 r8 = (defpackage.r89) r8
            java.util.List r1 = r8.o
        L51:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s86.e(s86, long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.h25
    public ExecutorService a() {
        return (ExecutorService) this.b;
    }

    @Override // defpackage.h25
    public ExecutorService b() {
        return (ExecutorService) this.o;
    }

    @Override // defpackage.h25
    public ExecutorService c() {
        return (ExecutorService) this.c;
    }

    @Override // defpackage.h25
    public ExecutorService d() {
        return (ExecutorService) this.a;
    }

    @Override // defpackage.h25
    public ExecutorService f() {
        return (ExecutorService) this.a;
    }

    public void g(String str, String str2) {
        ((xe6) this.c).f(str, str2);
    }

    public n80 h() {
        String strG = ((Range) this.a) == null ? " bitrate" : "";
        if (((Integer) this.b) == null) {
            strG = strG.concat(" sourceFormat");
        }
        if (((Integer) this.c) == null) {
            strG = hr1.g(strG, " source");
        }
        if (((Range) this.o) == null) {
            strG = hr1.g(strG, " sampleRate");
        }
        if (((Integer) this.X) == null) {
            strG = hr1.g(strG, " channelCount");
        }
        if (strG.isEmpty()) {
            return new n80((Range) this.a, ((Integer) this.b).intValue(), ((Integer) this.c).intValue(), (Range) this.o, ((Integer) this.X).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strG));
    }

    @Override // defpackage.h25
    public ExecutorService i() {
        return (ExecutorService) this.a;
    }

    public lac j() {
        sm6 sm6Var = (sm6) this.a;
        if (sm6Var == null) {
            throw new IllegalStateException("url == null".toString());
        }
        String str = (String) this.b;
        ye6 ye6VarH = ((xe6) this.c).h();
        d8 d8Var = (d8) this.o;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.X;
        byte[] bArr = nze.a;
        return new lac(sm6Var, str, ye6VarH, d8Var, linkedHashMap.isEmpty() ? iw4.a : Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap)));
    }

    public void k() {
        gt0.i();
        j54 j54Var = (j54) this.c;
        j54Var.getClass();
        gt0.i();
        x80 x80Var = (x80) j54Var.o;
        Objects.requireNonNull(x80Var);
        yic yicVar = (yic) j54Var.b;
        Objects.requireNonNull(yicVar);
        j54Var.getClass();
        cs6 cs6Var = x80Var.b;
        Objects.requireNonNull(cs6Var);
        cs6Var.a();
        cs6 cs6Var2 = x80Var.b;
        Objects.requireNonNull(cs6Var2);
        ct0.A(cs6Var2.e).c(new rw1(yicVar, 0), pa2.A());
        cs6 cs6Var3 = x80Var.c;
        if (cs6Var3 != null) {
            cs6Var3.a();
            ct0.A(x80Var.c.e).c(new rw1(null, 1), pa2.A());
        }
        ((r4b) this.o).getClass();
    }

    public void l(String str, String str2) {
        ((xe6) this.c).n(str, str2);
    }

    public void m(String str, d8 d8Var) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }
        if (d8Var == null) {
            if (!(!(str.equals(HttpPost.METHOD_NAME) || str.equals(HttpPut.METHOD_NAME) || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")))) {
                throw new IllegalArgumentException(wn6.i("method ", str, " must have a request body.").toString());
            }
        } else if (!ez3.S(str)) {
            throw new IllegalArgumentException(wn6.i("method ", str, " must not have a request body.").toString());
        }
        this.b = str;
        this.o = d8Var;
    }

    public void n(String str) {
        ((xe6) this.c).m(str);
    }

    public void o(h90 h90Var) {
        hs1 hs1Var = new hs1();
        hb0 hb0Var = (hb0) this.a;
        if (hb0Var == null) {
            throw new NullPointerException("Null transportContext");
        }
        String str = (String) this.b;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        if (((hs1) this.o) == null) {
            throw new NullPointerException("Null transformer");
        }
        cy4 cy4Var = (cy4) this.c;
        if (cy4Var == null) {
            throw new NullPointerException("Null encoding");
        }
        tre treVar = (tre) this.X;
        treVar.getClass();
        t3b t3bVar = t3b.a;
        ydc ydcVarA = hb0.a();
        ydcVarA.I(hb0Var.a);
        ydcVarA.o = t3bVar;
        ydcVarA.c = hb0Var.b;
        hb0 hb0VarR = ydcVarA.r();
        yd3 yd3Var = new yd3();
        yd3Var.f = new HashMap();
        yd3Var.d = Long.valueOf(treVar.a.a());
        yd3Var.e = Long.valueOf(treVar.b.a());
        yd3Var.a = str;
        u29 u29Var = (u29) h90Var.a;
        u29Var.getClass();
        jj7 jj7Var = nhb.a;
        jj7Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            jj7Var.t(u29Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        yd3Var.c = new cx4(cy4Var, byteArrayOutputStream.toByteArray());
        yd3Var.b = null;
        i90 i90VarC = yd3Var.c();
        ia4 ia4Var = (ia4) treVar.c;
        ia4Var.getClass();
        ia4Var.b.execute(new wc3(ia4Var, hb0VarR, hs1Var, i90VarC, 1));
    }

    public void p(String str) {
        if (str == null) {
            ((LinkedHashMap) this.X).remove(Object.class);
            return;
        }
        if (((LinkedHashMap) this.X).isEmpty()) {
            this.X = new LinkedHashMap();
        }
        ((LinkedHashMap) this.X).put(Object.class, Object.class.cast(str));
    }

    public void q(String str) {
        if (p0e.Q(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (p0e.Q(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        u93 u93Var = new u93();
        u93Var.j(null, str);
        this.a = u93Var.b();
    }
}
