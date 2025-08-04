package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.TypedValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.a;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class ia7 extends whd {
    public final /* synthetic */ int b;

    public /* synthetic */ ia7(int i) {
        this.b = i;
    }

    @Override // defpackage.whd
    public final Object b(w4 w4Var) {
        switch (this.b) {
            case 0:
                return new wk7((tt0) w4Var.c(tt0.class), (ku3) w4Var.c(ku3.class), (g2b) w4Var.c(j2b.class), (gl7) w4Var.c(gl7.class), (pae) w4Var.c(pae.class), ((Context) w4Var.c(Context.class)).getContentResolver(), (bf5) w4Var.c(bf5.class));
            case 1:
                return ((wk7) w4Var.c(wk7.class)).f;
            case 2:
                return new l8f((Context) w4Var.c(Context.class), (ed3) w4Var.c(ed3.class), (oa7) w4Var.c(oa7.class), (mbe) w4Var.c(mbe.class), (j2b) w4Var.c(j2b.class), (pk) w4Var.c(pk.class), (lce) w4Var.c(lce.class), (ad3) w4Var.c(ad3.class), (tt0) w4Var.c(tt0.class), (bf5) w4Var.c(bf5.class));
            case 3:
                return vl.b();
            case 4:
                Context context = (Context) w4Var.c(Context.class);
                xzc xzcVar = (xzc) w4Var.c(xzc.class);
                pae paeVar = (pae) w4Var.c(pae.class);
                mg5 mg5Var = (mg5) w4Var.c(mg5.class);
                to8 to8Var = (to8) w4Var.c(to8.class);
                f03 f03Var = (f03) w4Var.c(f03.class);
                tt0 tt0Var = (tt0) w4Var.c(tt0.class);
                aq aqVar = (aq) w4Var.c(aq.class);
                i4a i4aVar = (i4a) w4Var.c(i4a.class);
                ku3 ku3Var = (ku3) w4Var.c(ku3.class);
                return new nb9(context, xzcVar, paeVar, mg5Var, to8Var, f03Var, tt0Var, aqVar, i4aVar, ku3Var, w4Var.d(y6a.class), w4Var.d(bv2.class));
            case 5:
                return new ebe((g15) w4Var.c(g15.class), w4Var.d(fbe.class), w4Var.d(bd.class), w4Var.d(aa4.class), w4Var.d(f03.class), w4Var.d(zy9.class), w4Var.d(pk.class), (pae) w4Var.c(pae.class), w4Var.d(h0a.class));
            case 6:
                return new yp6((Context) w4Var.c(Context.class));
            case 7:
                return new gtf((a) w4Var.c(a.class), (mtf) w4Var.c(mtf.class), w4Var.d(x4a.class));
            case 8:
                r7e r7eVarD = w4Var.d(bd.class);
                r7e r7eVarD2 = w4Var.d(fp.class);
                r7e r7eVarD3 = w4Var.d(ed3.class);
                r7e r7eVarD4 = w4Var.d(tf4.class);
                r7e r7eVarD5 = w4Var.d(ezd.class);
                r7e r7eVarD6 = w4Var.d(g2b.class);
                r7e r7eVarD7 = w4Var.d(jee.class);
                r7e r7eVarD8 = w4Var.d(luf.class);
                r7e r7eVarD9 = w4Var.d(mf6.class);
                r7e r7eVarD10 = w4Var.d(n1b.class);
                r7e r7eVarD11 = w4Var.d(t52.class);
                r7e r7eVarD12 = w4Var.d(zs7.class);
                r7e r7eVarD13 = w4Var.d(xce.class);
                r7e r7eVarD14 = w4Var.d(di7.class);
                w4Var.d(pv3.class);
                return new a(r7eVarD, r7eVarD2, r7eVarD3, r7eVarD4, r7eVarD5, r7eVarD6, r7eVarD7, r7eVarD8, r7eVarD9, r7eVarD10, r7eVarD11, r7eVarD12, r7eVarD13, r7eVarD14, w4Var.d(mbe.class), w4Var.d(mna.class), w4Var.d(hz3.class));
            case 9:
                return new r10((Context) w4Var.c(Application.class), (b00) w4Var.c(b00.class), (zpc) w4Var.c(zpc.class));
            case 10:
                return (wz) w4Var.c(r10.class);
            case 11:
                return new b00((bf5) w4Var.c(bf5.class), (mbe) w4Var.c(mbe.class), (g15) w4Var.c(g15.class));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                mbe mbeVar = (mbe) w4Var.c(mbe.class);
                q7f q7fVar = new q7f();
                Collections.newSetFromMap(new ConcurrentHashMap());
                ((nbe) mbeVar).a();
                return q7fVar;
            case 13:
                return new st7((cbe) w4Var.c(cbe.class), new qr4(7));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                r7e r7eVar = new r7e(yr3.w0);
                if (oae.b != null) {
                    udd.R("TamContextAndroid", null, "TamContext is already initialized", Arrays.copyOf(new Object[0], 0));
                } else {
                    oae.b = new oae(r7eVar);
                    oae.c.countDown();
                }
                return oae.a();
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new cbe((Context) w4Var.c(Context.class), w4Var.d(pc0.class), w4Var.d(w6a.class), w4Var.d(t52.class), w4Var.d(di3.class), w4Var.d(f03.class), new r7e(new jq2(w4Var, 3)));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new yy5((gr6) w4Var.c(gr6.class), w4Var.d(mbe.class), w4Var.d(g15.class), w4Var.d(tf4.class));
            case LangUtils.HASH_SEED /* 17 */:
                return new bv6((Context) w4Var.c(Context.class), (ku3) w4Var.c(ku3.class), (pae) w4Var.c(pae.class), w4Var.d(qna.class));
            case 18:
                return new mce(w4Var.d(bd.class));
            case 19:
                w4Var.d(mbe.class);
                Context context2 = (Context) w4Var.c(Context.class);
                if (a24.X(80 * dh4.c().getDisplayMetrics().density) <= 0) {
                    TypedValue.applyDimension(1, 80.0f, context2.getResources().getDisplayMetrics());
                }
                if (wud.b == null) {
                    synchronized (wud.a) {
                        try {
                            if (wud.b == null) {
                                wud.b = new wud();
                            }
                        } finally {
                        }
                    }
                }
                return wud.b;
            case 20:
                return new fbe(w4Var.d(b34.class), w4Var.d(bd.class), w4Var.d(hjb.class), w4Var.d(pk.class), w4Var.d(di7.class), w4Var.d(so1.class));
            case 21:
                return new nae((Context) w4Var.c(Context.class), new b51(w4Var.d(di3.class)), (qmc) ((nbe) ((mbe) w4Var.c(mbe.class))).d.getValue(), (zy9) w4Var.c(zy9.class), (zz9) w4Var.c(zz9.class), (a04) w4Var.c(a04.class), (g2b) w4Var.c(g2b.class), (g15) w4Var.c(g15.class));
            case 22:
                return new x7();
            case 23:
                return new oib(w4Var.d(yae.class), w4Var.d(pv3.class));
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                Context context3 = (Context) w4Var.c(Context.class);
                mbe mbeVar2 = (mbe) w4Var.c(mbe.class);
                nu4 nu4Var = (nu4) w4Var.c(uu4.class);
                return new mu4(context3, mbeVar2, nu4Var);
            case 25:
                return new pu4(w4Var.d(n1b.class), w4Var.d(t52.class), w4Var.d(di3.class), w4Var.d(mbe.class), w4Var.d(g15.class), w4Var.d(mu4.class));
            case 26:
                Context context4 = (Context) w4Var.c(Context.class);
                j2b j2bVar = (j2b) w4Var.c(j2b.class);
                x7 x7Var = (x7) w4Var.c(x7.class);
                n1b n1bVar = (n1b) w4Var.c(n1b.class);
                t52 t52Var = (t52) w4Var.c(t52.class);
                di3 di3Var = (di3) w4Var.c(di3.class);
                w4Var.d(cyc.class);
                return new xce(context4, j2bVar, x7Var, n1bVar, t52Var, di3Var);
            case 27:
                Context context5 = (Context) w4Var.c(Context.class);
                tt0 tt0Var2 = (tt0) w4Var.c(tt0.class);
                r7e r7eVarD15 = w4Var.d(cyc.class);
                w4Var.d(fp.class);
                nb9 nb9Var = (nb9) w4Var.c(nb9.class);
                w4Var.d(j2b.class);
                r7e r7eVarD16 = w4Var.d(g15.class);
                r7e r7eVarD17 = w4Var.d(to8.class);
                w4Var.d(t52.class);
                return new h30(context5, tt0Var2, r7eVarD15, nb9Var, r7eVarD16, r7eVarD17, w4Var.d(pae.class));
            case 28:
                return new b34((Context) w4Var.c(Context.class), w4Var.d(o7a.class), w4Var.d(o54.class), w4Var.d(w6a.class), w4Var.d(t52.class), w4Var.d(pc0.class), w4Var.d(f03.class), new r7e(new jq2(w4Var, 5)));
            default:
                r7e r7eVarD18 = w4Var.d(hjb.class);
                w4Var.d(m14.class);
                return new m19(r7eVarD18, w4Var.d(kq9.class), w4Var.d(mr9.class), w4Var.a(pp7.class));
        }
    }
}
