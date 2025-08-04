package defpackage;

import android.content.Context;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.logout.a;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class ef4 implements wy6 {
    public final /* synthetic */ int a;

    public /* synthetic */ ef4(int i) {
        this.a = i;
    }

    @Override // defpackage.wy6
    public final Object a(w4 w4Var) {
        switch (this.a) {
            case 0:
                f03 f03Var = (f03) w4Var.c(f03.class);
                return new hk7(new hge(mtb.oneme_settings_iar_market_build_condition), new vz0(0, f03Var, f03.class, "isEnableInAppReviewNotFromMarketBuild", "isEnableInAppReviewNotFromMarketBuild()Z", 0, 23), new f(1, f03Var, f03.class, "setEnableInAppReviewNotFromMarketBuild", "setEnableInAppReviewNotFromMarketBuild(Z)V", 0, 17), 0, 24);
            case 1:
                f03 f03Var2 = (f03) w4Var.c(f03.class);
                return new hk7(new hge(mtb.oneme_settings_web_app_ssl), new vz0(0, f03Var2, f03.class, "isDisableWebAppSsl", "isDisableWebAppSsl()Z", 0, 24), new f(1, f03Var2, f03.class, "setDisableWebAppSsl", "setDisableWebAppSsl(Z)V", 0, 18), 0, 24);
            case 2:
                return new wz0(1);
            case 3:
                return new t7d(1);
            case 4:
                return new zv6(w4Var.d(Context.class), w4Var.d(f03.class), w4Var.d(rf4.class), w4Var.d(q0a.class));
            case 5:
                return new ezc(w4Var.d(d34.class), (f03) w4Var.c(f03.class));
            case 6:
                return new nbd(w4Var.d(Context.class), w4Var.d(pae.class));
            case 7:
                return new of4();
            case 8:
                return new kie(w4Var.d(pae.class));
            case 9:
                return new ef6(w4Var.d(Context.class), w4Var.d(mg5.class), w4Var.d(pae.class), w4Var.d(hba.class));
            case 10:
                return new ed(w4Var.d(hba.class), w4Var.d(in7.class), 0);
            case 11:
                return new ed(w4Var.d(t52.class), w4Var.d(p7a.class), 1);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new b98(1);
            case 13:
                return new t7d(2);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                r7e r7eVarD = w4Var.d(ip.class);
                r7e r7eVarD2 = w4Var.d(dhe.class);
                r7e r7eVarD3 = w4Var.d(f03.class);
                r7e r7eVarD4 = w4Var.d(pae.class);
                r7e r7eVarD5 = w4Var.d(Context.class);
                r7e r7eVarD6 = w4Var.d(rp8.class);
                w4Var.d(bv2.class);
                return new ny(r7eVarD, r7eVarD2, r7eVarD3, r7eVarD4, r7eVarD5, r7eVarD6, w4Var.d(zf3.class), w4Var.d(w6a.class));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return ra6.a;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new b98(2);
            case LangUtils.HASH_SEED /* 17 */:
                yt6 yt6Var = (yt6) w4Var.c(yt6.class);
                yt6Var.getClass();
                if (((zy9) pt6.a.getAccessor().c(zy9.class)).d()) {
                    return yt6Var.c;
                }
                yt6Var.c = null;
                return null;
            case 18:
                return new q49((s5a) w4Var.c(s5a.class), (pae) w4Var.c(pae.class), (a) w4Var.c(a.class), w4Var.d(qhb.class), w4Var.d(en0.class));
            case 19:
                return (lr2) w4Var.c(q49.class);
            case 20:
                return new t7d(3);
            case 21:
                return new u76(w4Var.d(ap3.class), w4Var.d(r2a.class));
            case 22:
                return new b98(3);
            case 23:
                return new na7();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new ef7(w4Var.d(di3.class), w4Var.d(t52.class), w4Var.d(bv2.class), w4Var.d(gg7.class), w4Var.d(pk.class), w4Var.d(to8.class), w4Var.d(pae.class), w4Var.d(j92.class), w4Var.d(i92.class), w4Var.d(td7.class), w4Var.d(f03.class), w4Var.d(jb5.class), w4Var.d(h0a.class), w4Var.d(d34.class), w4Var.d(n76.class), w4Var.d(v72.class), w4Var.d(zy9.class));
            case 25:
                return lo7.a;
            case 26:
                return new t7d(4);
            case 27:
                return new ho3(1, w4Var.d(kfc.class));
            case 28:
                return new b98(0);
            default:
                return j29.a;
        }
    }
}
