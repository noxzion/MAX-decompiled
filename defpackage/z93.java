package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.Collections;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class z93 extends whd {
    public final /* synthetic */ int b;

    public /* synthetic */ z93(int i) {
        this.b = i;
    }

    @Override // defpackage.whd
    public final Object b(w4 w4Var) {
        switch (this.b) {
            case 0:
                return new a27(((n3a) ((pae) y93.i.getValue())).b());
            case 1:
                return new cs7(((n3a) ((pae) y93.i.getValue())).c());
            case 2:
                r7e r7eVarD = w4Var.d(pae.class);
                r7e r7eVarD2 = w4Var.d(ap3.class);
                r7e r7eVarD3 = w4Var.d(o2b.class);
                r7e r7eVarD4 = w4Var.d(q2b.class);
                dna dnaVar = (dna) w4Var.c(dna.class);
                Context context = (Context) w4Var.c(Context.class);
                return new wk3(r7eVarD, r7eVarD2, w4Var.d(w94.class), r7eVarD3, r7eVarD4, w4Var.d(kn3.class), dnaVar, context, (rj3) w4Var.c(rj3.class));
            case 3:
                return new y24(w4Var.a(z24.class));
            case 4:
                return new d34(w4Var.d(y24.class), new r7e(new jq2(w4Var, 2)), w4Var.d(f34.class), w4Var.d(v24.class));
            case 5:
                return new lw5(w4Var.d(f03.class), w4Var.d(ap3.class), w4Var.d(ny.class), w4Var.d(bv2.class));
            case 6:
                return new cv5(w4Var);
            case 7:
                otf otfVar = new otf();
                otfVar.b = "legacy";
                otfVar.a = new h0b(1048576, 2097152, new SparseIntArray(), -1);
                return new g0b(new f0b(otfVar));
            case 8:
                return ((g0b) w4Var.c(g0b.class)).a();
            case 9:
                gr6 gr6Var = (gr6) w4Var.c(gr6.class);
                gr6Var.getClass();
                return new hr6(gr6Var);
            case 10:
                Context context2 = (Context) w4Var.c(Context.class);
                r7e r7eVarD5 = w4Var.d(mg5.class);
                rh4 rh4Var = new rh4(context2);
                rh4Var.a = "fresco";
                rh4Var.b = new uz3(2, r7eVarD5);
                rh4Var.c = 314572800L;
                rh4Var.d = 104857600L;
                rh4Var.e = 52428800L;
                sh4 sh4Var = new sh4(rh4Var);
                gr6 gr6Var2 = new gr6(context2);
                gr6Var2.f = new gbe(w4Var.d(qw9.class));
                gr6Var2.g = (g0b) w4Var.c(g0b.class);
                gr6Var2.e = sh4Var;
                gr6Var2.i = sh4Var;
                mn mnVar = new mn(19, false);
                mnVar.s(gp0.g, l06.a, new k06(w4Var.d(g0b.class), w4Var.d(mxa.class)));
                mnVar.s(wx3.e, ck7.a, new dk7((Context) w4Var.c(Context.class), ((n3a) ((pae) w4Var.c(pae.class))).c()));
                gr6Var2.j = new b2b(mnVar);
                gr6Var2.c = vl4.a;
                gr6Var2.a = new hae();
                gr6Var2.h = Collections.singleton(new uac());
                r7e r7eVarD6 = w4Var.d(x4a.class);
                final j8e j8eVar = new j8e();
                j8eVar.a = r7eVarD6;
                final int i = 0;
                j8eVar.b = new r7e(new s16() { // from class: d06
                    @Override // defpackage.s16
                    public final Object invoke() {
                        j8e j8eVar2 = j8eVar;
                        switch (i) {
                            case 0:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).b();
                            case 1:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).a();
                            case 2:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).a();
                            default:
                                int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                                x4a x4aVar = (x4a) ((t97) j8eVar2.a).getValue();
                                k77[] k77VarArr = x4a.p;
                                return x4aVar.h(x4aVar.e(iAvailableProcessors, "frsc-sch", iAvailableProcessors, 5), "frsc-sch");
                        }
                    }
                });
                final int i2 = 1;
                j8eVar.c = new r7e(new s16() { // from class: d06
                    @Override // defpackage.s16
                    public final Object invoke() {
                        j8e j8eVar2 = j8eVar;
                        switch (i2) {
                            case 0:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).b();
                            case 1:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).a();
                            case 2:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).a();
                            default:
                                int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                                x4a x4aVar = (x4a) ((t97) j8eVar2.a).getValue();
                                k77[] k77VarArr = x4a.p;
                                return x4aVar.h(x4aVar.e(iAvailableProcessors, "frsc-sch", iAvailableProcessors, 5), "frsc-sch");
                        }
                    }
                });
                final int i3 = 2;
                j8eVar.o = new r7e(new s16() { // from class: d06
                    @Override // defpackage.s16
                    public final Object invoke() {
                        j8e j8eVar2 = j8eVar;
                        switch (i3) {
                            case 0:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).b();
                            case 1:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).a();
                            case 2:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).a();
                            default:
                                int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                                x4a x4aVar = (x4a) ((t97) j8eVar2.a).getValue();
                                k77[] k77VarArr = x4a.p;
                                return x4aVar.h(x4aVar.e(iAvailableProcessors, "frsc-sch", iAvailableProcessors, 5), "frsc-sch");
                        }
                    }
                });
                final int i4 = 3;
                new r7e(new s16() { // from class: d06
                    @Override // defpackage.s16
                    public final Object invoke() {
                        j8e j8eVar2 = j8eVar;
                        switch (i4) {
                            case 0:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).b();
                            case 1:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).a();
                            case 2:
                                return ((x4a) ((t97) j8eVar2.a).getValue()).a();
                            default:
                                int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                                x4a x4aVar = (x4a) ((t97) j8eVar2.a).getValue();
                                k77[] k77VarArr = x4a.p;
                                return x4aVar.h(x4aVar.e(iAvailableProcessors, "frsc-sch", iAvailableProcessors, 5), "frsc-sch");
                        }
                    }
                });
                gr6Var2.d = j8eVar;
                return gr6Var2;
            case 11:
                w4Var.c(j06.class);
                return ir6.g();
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return ((ir6) w4Var.c(ir6.class)).f();
            case 13:
                return ((ir6) w4Var.c(ir6.class)).i();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return ((ir6) w4Var.c(ir6.class)).h();
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new fb6((Context) w4Var.c(Context.class), w4Var.d(x4a.class), w4Var.d(xzc.class));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new wt6();
            case LangUtils.HASH_SEED /* 17 */:
                return new yp((Context) w4Var.c(Context.class));
            case 18:
                return new yt6((Context) w4Var.c(Context.class));
            case 19:
                return xt6.a;
            case 20:
                return new s5a(w4Var.d(bf5.class), w4Var.d(fr6.class), w4Var.d(g0b.class), w4Var.d(qhb.class), w4Var.d(en0.class), w4Var.d(pae.class));
            case 21:
                return new fw6(w4Var);
            case 22:
                return new qhb((Context) w4Var.c(Context.class), w4Var.d(ir6.class), w4Var.d(en0.class));
            case 23:
                return new ka7();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return (pbe) w4Var.c(fp.class);
            case 25:
                Context context3 = (Context) w4Var.c(Context.class);
                r7e r7eVarD7 = w4Var.d(j2b.class);
                r7e r7eVarD8 = w4Var.d(yt4.class);
                mtf mtfVar = (mtf) w4Var.c(mtf.class);
                w4Var.d(b34.class);
                return new fp(context3, r7eVarD7, r7eVarD8, mtfVar, (o54) w4Var.c(o54.class), w4Var.d(en9.class), w4Var.d(o7a.class), w4Var.d(h7a.class), w4Var.d(p7a.class), w4Var.d(m19.class), w4Var.d(bbe.class), w4Var.d(t52.class));
            case 26:
                return new cyc((Context) w4Var.c(Context.class));
            case 27:
                Context context4 = (Context) w4Var.c(Context.class);
                g15 g15Var = (g15) w4Var.c(g15.class);
                j2b j2bVar = (j2b) w4Var.c(j2b.class);
                nb9 nb9Var = (nb9) w4Var.c(nb9.class);
                h30 h30Var = (h30) w4Var.c(h30.class);
                ed3 ed3Var = (ed3) w4Var.c(ed3.class);
                oa7 oa7Var = (oa7) w4Var.c(oa7.class);
                tf4 tf4Var = (tf4) w4Var.c(tf4.class);
                tg tgVar = (tg) w4Var.c(tg.class);
                to8 to8Var = (to8) w4Var.c(to8.class);
                l8f l8fVar = (l8f) w4Var.c(l8f.class);
                mbe mbeVar = (mbe) w4Var.c(mbe.class);
                r10 r10Var = (r10) w4Var.c(r10.class);
                fp fpVar = (fp) w4Var.c(fp.class);
                tt0 tt0Var = (tt0) w4Var.c(tt0.class);
                t52 t52Var = (t52) w4Var.c(t52.class);
                f35 f35Var = (f35) w4Var.c(f35.class);
                return new s98(context4, g15Var, j2bVar, nb9Var, h30Var, ed3Var, oa7Var, tf4Var, tgVar, to8Var, l8fVar, mbeVar, r10Var, fpVar, tt0Var, t52Var, f35Var);
            case 28:
                return new p0a((ua3) w4Var.c(ua3.class), (Context) w4Var.c(Context.class), w4Var.d(o4a.class));
            default:
                return new oda(w4Var.d(jr0.class), (Context) w4Var.c(Context.class), (j2b) w4Var.c(j2b.class), w4Var.d(o4a.class));
        }
    }
}
