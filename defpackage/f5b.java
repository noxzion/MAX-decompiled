package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class f5b {
    public final r7e A;
    public final r7e B;
    public final r7e C;
    public final ContentResolver a;
    public final b5b b;
    public final bm3 c;
    public final boolean d;
    public final v4b e;
    public final vl4 f;
    public final boolean g;
    public final wr6 h;
    public final Set i;
    public final LinkedHashMap j = new LinkedHashMap();
    public final LinkedHashMap k = new LinkedHashMap();
    public final r7e l;
    public final r7e m;
    public final r7e n;
    public final r7e o;
    public final r7e p;
    public final r7e q;
    public final r7e r;
    public final r7e s;
    public final r7e t;
    public final r7e u;
    public final r7e v;
    public final r7e w;
    public final r7e x;
    public final r7e y;
    public final r7e z;

    public f5b(ContentResolver contentResolver, b5b b5bVar, bm3 bm3Var, boolean z, v4b v4bVar, vl4 vl4Var, boolean z2, wr6 wr6Var, Set set) {
        this.a = contentResolver;
        this.b = b5bVar;
        this.c = bm3Var;
        this.d = z;
        this.e = v4bVar;
        this.f = vl4Var;
        this.g = z2;
        this.h = wr6Var;
        this.i = set;
        new LinkedHashMap();
        final int i = 0;
        this.l = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i2 = 17;
        this.m = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i2) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i3 = 1;
        this.n = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i3) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i4 = 2;
        this.o = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i4) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i5 = 3;
        this.p = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i5) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i6 = 4;
        this.q = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i6) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i7 = 5;
        this.r = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i7) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i8 = 6;
        this.s = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i8) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i9 = 7;
        this.t = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i9) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i10 = 8;
        this.u = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i10) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i11 = 9;
        this.v = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i11) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i12 = 10;
        this.w = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i12) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i13 = 11;
        this.x = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i13) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i14 = 12;
        this.y = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i14) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i15 = 13;
        this.z = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i15) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i16 = 14;
        this.A = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i16) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i17 = 15;
        this.B = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i17) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
        final int i18 = 16;
        this.C = new r7e(new s16(this) { // from class: e5b
            public final /* synthetic */ f5b b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f5b f5bVar = this.b;
                switch (i18) {
                    case 0:
                        n06.s();
                        return new v9((y4b) f5bVar.p.getValue(), 1);
                    case 1:
                        n06.s();
                        return new v9((y4b) f5bVar.u.getValue(), 1);
                    case 2:
                        n06.s();
                        return f5bVar.i((y4b) f5bVar.r.getValue());
                    case 3:
                        n06.s();
                        v4b v4bVar2 = f5bVar.e;
                        y4b y4bVar = (y4b) f5bVar.r.getValue();
                        f5bVar.b.getClass();
                        return new bie(y4bVar, v4bVar2, 0);
                    case 4:
                        n06.s();
                        b5b b5bVar2 = f5bVar.b;
                        y4b y4bVar2 = (y4b) f5bVar.p.getValue();
                        b5bVar2.getClass();
                        return new v9(y4bVar2, 2);
                    case 5:
                        n06.s();
                        return f5bVar.k(f5bVar.c);
                    case 6:
                        n06.s();
                        b5b b5bVar3 = f5bVar.b;
                        y4b y4bVar3 = (y4b) f5bVar.t.getValue();
                        b5bVar3.getClass();
                        return new v9(y4bVar3, 2);
                    case 7:
                        n06.s();
                        v4b v4bVar3 = f5bVar.e;
                        b5b b5bVar4 = f5bVar.b;
                        return new bie(f5bVar.l(new fz3(b5bVar4.j.f(), b5bVar4.k, 1)), v4bVar3, 0);
                    case 8:
                        n06.s();
                        v4b v4bVar4 = f5bVar.e;
                        b5b b5bVar5 = f5bVar.b;
                        return new bie(f5bVar.l(new zj7(b5bVar5.j.f(), b5bVar5.k, b5bVar5.a, 0)), v4bVar4, 0);
                    case 9:
                        b5b b5bVar6 = f5bVar.b;
                        fz3 fz3Var = new fz3(b5bVar6.j.f(), b5bVar6.k, 1);
                        b5b b5bVar7 = f5bVar.b;
                        return f5bVar.j(fz3Var, new wie[]{new gk7(b5bVar7.j.i(), b5bVar7.k, b5bVar7.a)});
                    case 10:
                        b5b b5bVar8 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar8.j.f(), b5bVar8.a, 1));
                    case 11:
                        b5b b5bVar9 = f5bVar.b;
                        ExecutorService executorServiceF = b5bVar9.j.f();
                        ContentResolver contentResolver2 = b5bVar9.a;
                        qe4 qe4Var = b5bVar9.k;
                        zj7 zj7Var = new zj7(executorServiceF, qe4Var, contentResolver2, 0);
                        h25 h25Var = b5bVar9.j;
                        return f5bVar.j(zj7Var, new wie[]{new ak7(h25Var.f(), qe4Var, b5bVar9.a), new gk7(h25Var.i(), qe4Var, b5bVar9.a)});
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        b5b b5bVar10 = f5bVar.b;
                        return f5bVar.h(new sl7(b5bVar10.j.c(), b5bVar10.a, 0));
                    case 13:
                        b5b b5bVar11 = f5bVar.b;
                        zj7 zj7Var2 = new zj7(b5bVar11.j.f(), b5bVar11.k, b5bVar11.a, 1);
                        b5b b5bVar12 = f5bVar.b;
                        return f5bVar.j(zj7Var2, new wie[]{new gk7(b5bVar12.j.i(), b5bVar12.k, b5bVar12.a)});
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        b5b b5bVar13 = f5bVar.b;
                        sj7 sj7Var = new sj7(b5bVar13.j.f(), b5bVar13.k, b5bVar13.b, 1);
                        b5b b5bVar14 = f5bVar.b;
                        return f5bVar.j(sj7Var, new wie[]{new gk7(b5bVar14.j.i(), b5bVar14.k, b5bVar14.a)});
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        b5b b5bVar15 = f5bVar.b;
                        sj7 sj7Var2 = new sj7(b5bVar15.j.f(), b5bVar15.k, b5bVar15.c, 0);
                        b5b b5bVar16 = f5bVar.b;
                        return f5bVar.j(sj7Var2, new wie[]{new gk7(b5bVar16.j.i(), b5bVar16.k, b5bVar16.a)});
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        b5b b5bVar17 = f5bVar.b;
                        b5bVar17.getClass();
                        return f5bVar.i(b5bVar17.b(new v9(new fz3(xn1.a, b5bVar17.k, 0), 0), true, f5bVar.h));
                    default:
                        n06.s();
                        return new v9((y4b) f5bVar.t.getValue(), 1);
                }
            }
        });
    }

    public final y4b a(tr6 tr6Var) {
        n06.s();
        Uri uri = tr6Var.b;
        int i = tr6Var.c;
        if (i == 0) {
            return (y4b) this.o.getValue();
        }
        r7e r7eVar = this.w;
        boolean z = tr6Var.g;
        switch (i) {
            case 2:
                return z ? f() : (y4b) r7eVar.getValue();
            case 3:
                return z ? f() : (y4b) this.v.getValue();
            case 4:
                if (z) {
                    return f();
                }
                String type = this.a.getType(uri);
                Map map = sh8.a;
                return type != null ? p0e.Q(type, "video/", false) : false ? (y4b) r7eVar.getValue() : (y4b) this.x.getValue();
            case 5:
                return (y4b) this.B.getValue();
            case 6:
                return (y4b) this.A.getValue();
            case 7:
                return (y4b) this.C.getValue();
            case 8:
                return (y4b) this.z.getValue();
            default:
                Set set = this.i;
                if (set != null) {
                    Iterator it = set.iterator();
                    if (it.hasNext()) {
                        hr1.r(it.next());
                        throw null;
                    }
                }
                throw new IllegalArgumentException(rf0.h("Unsupported uri scheme! Uri is: ", qr4.c(uri)));
        }
    }

    public final y4b b(tr6 tr6Var) {
        y4b v9Var;
        y4b y4bVarA = a(tr6Var);
        synchronized (this) {
            v9Var = (y4b) this.k.get(y4bVarA);
            if (v9Var == null) {
                this.b.getClass();
                v9Var = new v9(y4bVarA, 2);
                this.k.put(y4bVarA, v9Var);
            }
        }
        return v9Var;
    }

    public final y4b c(tr6 tr6Var) {
        n06.s();
        int i = tr6Var.v;
        y4b y4bVarA = a(tr6Var);
        return tr6Var.q != null ? g(y4bVarA) : y4bVarA;
    }

    public final y4b d(tr6 tr6Var) {
        qr4.e(tr6Var);
        int i = tr6Var.c;
        if (i == 0) {
            return (y4b) this.q.getValue();
        }
        if (i == 2 || i == 3) {
            return (y4b) this.s.getValue();
        }
        throw new IllegalArgumentException(rf0.h("Unsupported uri scheme for encoded image fetch! Uri is: ", qr4.c(tr6Var.b)));
    }

    public final y4b e(tr6 tr6Var) {
        n06.s();
        int i = tr6Var.c;
        qr4.e(tr6Var);
        if (i == 0) {
            return (y4b) this.l.getValue();
        }
        if (i == 2 || i == 3) {
            return (y4b) this.m.getValue();
        }
        if (i == 4) {
            return (y4b) this.n.getValue();
        }
        Set set = this.i;
        if (set != null) {
            Iterator it = set.iterator();
            if (it.hasNext()) {
                hr1.r(it.next());
                throw null;
            }
        }
        throw new IllegalArgumentException(rf0.h("Unsupported uri scheme for encoded image fetch! Uri is: ", qr4.c(tr6Var.b)));
    }

    public final y4b f() {
        return (y4b) this.y.getValue();
    }

    public final synchronized y4b g(y4b y4bVar) {
        y4b y4bVar2;
        y4bVar2 = (y4b) this.j.get(y4bVar);
        if (y4bVar2 == null) {
            b5b b5bVar = this.b;
            rh9 rh9Var = new rh9(y4bVar, b5bVar.p, b5bVar.j.c());
            b5b b5bVar2 = this.b;
            bn0 bn0Var = new bn0((qe4) b5bVar2.n, b5bVar2.o, rh9Var, 2);
            this.j.put(y4bVar, bn0Var);
            y4bVar2 = bn0Var;
        }
        return y4bVar2;
    }

    public final y4b h(y4b y4bVar) {
        b5b b5bVar = this.b;
        el8 el8Var = b5bVar.n;
        m54 m54Var = b5bVar.o;
        return new ym0(b5bVar.n, m54Var, new bie(new an0(m54Var, new bn0(el8Var, m54Var, y4bVar, 0)), this.e, 0), 0);
    }

    public final y4b i(y4b y4bVar) {
        boolean zW = n06.w();
        b5b b5bVar = this.b;
        if (!zW) {
            return h(b5bVar.a(y4bVar));
        }
        n06.g("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        try {
            return h(b5bVar.a(y4bVar));
        } finally {
            n06.m();
        }
    }

    public final y4b j(jk7 jk7Var, wie[] wieVarArr) {
        v9 v9Var = new v9(l(jk7Var), 0);
        b5b b5bVar = this.b;
        wr6 wr6Var = this.h;
        return i(new bie(b5bVar.b(new v9(wieVarArr), true, wr6Var), new rie(b5bVar.j.b(), b5bVar.b(v9Var, true, wr6Var)), 1));
    }

    public final synchronized gbc k(bm3 bm3Var) {
        b5b b5bVar;
        try {
            n06.s();
            b5bVar = this.b;
        } catch (Throwable th) {
            throw th;
        }
        return this.b.b(new v9(l(new rh9(b5bVar.k, b5bVar.d, bm3Var)), 0), this.d && this.f != vl4.c, this.h);
    }

    public final an0 l(y4b y4bVar) {
        boolean z = this.g;
        b5b b5bVar = this.b;
        if (z) {
            n06.s();
            o3e o3eVar = b5bVar.l;
            m54 m54Var = b5bVar.o;
            y4bVar = new vh4(o3eVar, m54Var, new vh4(o3eVar, m54Var, y4bVar, 1), 0);
        }
        qe4 qe4Var = (qe4) b5bVar.m;
        m54 m54Var2 = b5bVar.o;
        return new an0(m54Var2, b5bVar.s, new bn0(qe4Var, m54Var2, y4bVar, 1));
    }
}
