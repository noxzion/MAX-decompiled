package defpackage;

import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class rh2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ s16 b;

    public /* synthetic */ rh2(int i, s16 s16Var) {
        this.a = i;
        this.b = s16Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return new qh2(0, (jh2) this.b);
            case 1:
                return new qh2(1, (jh2) this.b);
            case 2:
                return new qh2(2, (p22) this.b);
            case 3:
                return new qh2(4, (hk2) this.b);
            case 4:
                return new qh2(3, (gk2) this.b);
            case 5:
                return new qh2(5, (gk2) this.b);
            case 6:
                return new qh2(6, (gk2) this.b);
            case 7:
                return new qh2(7, (p22) this.b);
            case 8:
                return new qh2(8, (gk2) this.b);
            case 9:
                return new qh2(9, (p22) this.b);
            case 10:
                return new qh2(10, (hk2) this.b);
            case 11:
                return new qh2(11, (gk2) this.b);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new qh2(12, (gk2) this.b);
            case 13:
                return new qh2(13, (x2) this.b);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new qh2(14, (hk2) this.b);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new qh2(15, (hk2) this.b);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new qh2(16, (hk2) this.b);
            case LangUtils.HASH_SEED /* 17 */:
                return new qh2(17, (gu2) this.b);
            case 18:
                return new qh2(18, (gu2) this.b);
            case 19:
                return new qh2(19, (hk2) this.b);
            case 20:
                return new qh2(20, (k63) this.b);
            case 21:
                return new qh2(21, (cb3) this.b);
            case 22:
                return new qh2(22, (sb3) this.b);
            case 23:
                return new qh2(23, (fe2) this.b);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new qh2(24, (fe2) this.b);
            case 25:
                return new qh2(25, (ll3) this.b);
            case 26:
                return new qh2(26, (xd3) this.b);
            case 27:
                return new qh2(27, (xd3) this.b);
            case 28:
                return new qh2(28, (xd3) this.b);
            default:
                return new qh2(29, (gz3) this.b);
        }
    }
}
