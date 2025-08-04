package defpackage;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class ae6 extends b97 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ s16 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ae6(int i, s16 s16Var) {
        super(0);
        this.a = i;
        this.b = s16Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                try {
                    return (List) this.b.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return hw4.a;
                }
            default:
                return (cbf) this.b.invoke();
        }
    }
}
