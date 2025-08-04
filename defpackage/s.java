package defpackage;

import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class s implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ s16 b;

    public /* synthetic */ s(int i, s16 s16Var) {
        this.a = i;
        this.b = s16Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return new r(0, (m) this.b);
            case 1:
                return new r(1, (x2) this.b);
            case 2:
                return new r(2, (c6) this.b);
            case 3:
                return new r(3, (m) this.b);
            case 4:
                return new r(4, (c6) this.b);
            case 5:
                return new r(5, (m) this.b);
            case 6:
                return new r(6, (m) this.b);
            case 7:
                return new r(7, (c6) this.b);
            case 8:
                return new r(8, (a01) this.b);
            case 9:
                return new r(9, (q61) this.b);
            case 10:
                return new r(10, (y61) this.b);
            case 11:
                return new r(11, (x2) this.b);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new r(12, (g81) this.b);
            case 13:
                return new r(13, (x2) this.b);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new r(14, (x2) this.b);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new r(15, (x2) this.b);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new r(16, (ud1) this.b);
            case LangUtils.HASH_SEED /* 17 */:
                return new r(17, (c6) this.b);
            case 18:
                return new r(18, (hg1) this.b);
            case 19:
                return new r(19, (nl1) this.b);
            case 20:
                return new r(20, (nl1) this.b);
            case 21:
                return new r(21, (di1) this.b);
            case 22:
                return new r(22, (q22) this.b);
            case 23:
                return new r(23, (q22) this.b);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new r(24, (p22) this.b);
            case 25:
                return new r(25, (x2) this.b);
            case 26:
                return new r(26, (fe2) this.b);
            case 27:
                return new r(27, (if2) this.b);
            case 28:
                return new r(28, (eh2) this.b);
            default:
                return new r(29, (eh2) this.b);
        }
    }
}
