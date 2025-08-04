package defpackage;

import android.content.Intent;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final /* synthetic */ class g91 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g91(h91 h91Var, k11 k11Var, boolean z) {
        this.a = 0;
        this.c = k11Var;
        this.b = z;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                Intent intent = (Intent) obj;
                intent.setAction("action-accept-call");
                k11 k11Var = (k11) this.c;
                CharSequence charSequence = k11Var.b;
                if (charSequence == null) {
                    charSequence = null;
                }
                intent.putExtra("incoming_param_name", charSequence);
                String str = k11Var.c;
                intent.putExtra("incoming_param_avatar", str != null ? Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 0) : null);
                Long l = k11Var.a;
                intent.putExtra("incoming_param_chat_id", l != null ? l.longValue() : 0L);
                intent.putExtra("incoming_param_is_video", this.b);
                return jue.a;
            case 1:
                ((Boolean) obj).booleanValue();
                ((gm1) this.c).K0.setVisibility(this.b ? 0 : 8);
                return jue.a;
            default:
                int iOrdinal = ((jba) obj).ordinal();
                fgb fgbVar = (fgb) this.c;
                if (iOrdinal == 0 || iOrdinal == 1) {
                    fgbVar.s();
                } else if (iOrdinal == 2) {
                    fgbVar.W0 = false;
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fgbVar.W0 = false;
                } else {
                    fgbVar.C(this.b);
                }
                return jue.a;
        }
    }

    public /* synthetic */ g91(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }
}
