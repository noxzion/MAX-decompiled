package defpackage;

import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class wq9 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ s16 b;

    public /* synthetic */ wq9(int i, s16 s16Var) {
        this.a = i;
        this.b = s16Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return new vq9(0, (m29) this.b);
            case 1:
                return new vq9(1, (m29) this.b);
            case 2:
                return new vq9(2, (qga) this.b);
            case 3:
                return new vq9(3, (zu4) this.b);
            case 4:
                return new vq9(4, (qga) this.b);
            case 5:
                return new vq9(5, (qk8) this.b);
            case 6:
                return new vq9(6, (tsa) this.b);
            case 7:
                return new vq9(7, (qga) this.b);
            case 8:
                return new vq9(8, (qga) this.b);
            case 9:
                return new vq9(9, (qga) this.b);
            case 10:
                return new vq9(10, (qga) this.b);
            case 11:
                return new vq9(11, (cua) this.b);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new vq9(12, (tua) this.b);
            case 13:
                return new vq9(13, (nya) this.b);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new vq9(14, (r7b) this.b);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new vq9(15, (nya) this.b);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new vq9(16, (fe2) this.b);
            case LangUtils.HASH_SEED /* 17 */:
                return new vq9(17, (fe2) this.b);
            case 18:
                return new vq9(18, (fe2) this.b);
            case 19:
                return new vq9(19, (fe2) this.b);
            case 20:
                return new vq9(20, (b4c) this.b);
            case 21:
                return new vq9(21, (fe2) this.b);
            case 22:
                return new vq9(22, (vfc) this.b);
            case 23:
                return new vq9(23, (vfc) this.b);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new vq9(24, (vfc) this.b);
            case 25:
                return new vq9(25, (vfc) this.b);
            case 26:
                return new vq9(26, (vfc) this.b);
            case 27:
                return new vq9(27, (d9d) this.b);
            case 28:
                return new vq9(28, (vfc) this.b);
            default:
                return new vq9(29, (vfc) this.b);
        }
    }
}
