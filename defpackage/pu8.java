package defpackage;

import android.view.View;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class pu8 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MessageWriteWidget b;

    public /* synthetic */ pu8(MessageWriteWidget messageWriteWidget, int i) {
        this.a = i;
        this.b = messageWriteWidget;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MessageWriteWidget messageWriteWidget = this.b;
        switch (this.a) {
            case 0:
                int i = messageWriteWidget.I0;
                if (i == 0) {
                    return;
                }
                nu8 nu8VarU0 = messageWriteWidget.u0();
                CharSequence charSequence = (CharSequence) messageWriteWidget.p0().getMessageState().getValue();
                Integer num = (Integer) messageWriteWidget.p0().getMessagePosition().getValue();
                nu8VarU0.getClass();
                int iT = hr1.t(i);
                if (iT == 0) {
                    nu8.C(nu8VarU0, null, null, null, 14);
                    return;
                }
                if (iT == 1) {
                    nu8VarU0.T0.m(null, new rt8(charSequence, num));
                    nu8VarU0.D(null);
                    return;
                } else {
                    if (iT != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    taf.o(nu8VarU0.D0, new yt8());
                    return;
                }
            default:
                k77[] k77VarArr = MessageWriteWidget.J0;
                messageWriteWidget.X.f.k = messageWriteWidget.p0().getText();
                nu8 nu8VarU02 = messageWriteWidget.u0();
                taf.o(nu8VarU02.D0, zt8.a);
                return;
        }
    }
}
