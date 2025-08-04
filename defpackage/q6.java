package defpackage;

import android.view.View;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.sdk.uikit.common.views.EmptySearchView;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class q6 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ s16 b;

    public /* synthetic */ q6(int i, s16 s16Var) {
        this.a = i;
        this.b = s16Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s16 s16Var = this.b;
        switch (this.a) {
            case 0:
                s16Var.invoke();
                break;
            case 1:
                s16Var.invoke();
                break;
            case 2:
                s16Var.invoke();
                break;
            case 3:
                s16Var.invoke();
                break;
            case 4:
                s16Var.invoke();
                break;
            case 5:
                if (s16Var != null) {
                    s16Var.invoke();
                    break;
                }
                break;
            case 6:
                s16Var.invoke();
                break;
            case 7:
                s16Var.invoke();
                break;
            case 8:
                s16Var.invoke();
                break;
            case 9:
                int i = EmptySearchView.w0;
                s16Var.invoke();
                break;
            case 10:
                s16Var.invoke();
                break;
            case 11:
                s16Var.invoke();
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                s16Var.invoke();
                break;
            case 13:
                s16Var.invoke();
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                s16Var.invoke();
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                s16Var.invoke();
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                s16Var.invoke();
                break;
            case LangUtils.HASH_SEED /* 17 */:
                s16Var.invoke();
                break;
            case 18:
                s16Var.invoke();
                break;
            case 19:
                s16Var.invoke();
                break;
            case 20:
                s16Var.invoke();
                break;
            case 21:
                s16Var.invoke();
                break;
            case 22:
                s16Var.invoke();
                break;
            case 23:
                s16Var.invoke();
                break;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                s16Var.invoke();
                break;
            case 25:
                s16Var.invoke();
                break;
            case 26:
                s16Var.invoke();
                break;
            default:
                s16Var.invoke();
                break;
        }
    }
}
