package defpackage;

import android.content.Context;
import android.view.View;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class c23 extends ao8 {
    public final /* synthetic */ int X0;
    public final u16 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c23(Context context, h87 h87Var, int i) {
        super(context, new b23(context));
        this.X0 = i;
        switch (i) {
            case 1:
                super(context, new h23(context));
                this.Y0 = h87Var;
                break;
            case 2:
                super(context, new thd(context));
                this.Y0 = h87Var;
                break;
            case 3:
                super(context, new uhd(context));
                this.Y0 = h87Var;
                break;
            default:
                this.Y0 = h87Var;
                break;
        }
    }

    @Override // defpackage.ao8
    public final void M(MessageModel messageModel) {
        switch (this.X0) {
            case 0:
                rz rzVar = messageModel.y0.d;
                w13 w13Var = rzVar instanceof w13 ? (w13) rzVar : null;
                if (w13Var != null) {
                    b23 b23Var = (b23) this.M0;
                    b23Var.setModel(w13Var);
                    b23Var.setOnFinalImageSetCallback(new to1(this, w13Var, messageModel, 3));
                    break;
                }
                break;
            case 1:
                rz rzVar2 = messageModel.y0.d;
                w13 w13Var2 = rzVar2 instanceof w13 ? (w13) rzVar2 : null;
                if (w13Var2 != null) {
                    h23 h23Var = (h23) this.M0;
                    h23Var.setModel(w13Var2);
                    h23Var.setOnFinalImageSetCallback(new to1(this, w13Var2, messageModel, 4));
                    break;
                }
                break;
            case 2:
                rz rzVar3 = messageModel.y0.d;
                qhd qhdVar = rzVar3 instanceof qhd ? (qhd) rzVar3 : null;
                if (qhdVar != null) {
                    View view = this.M0;
                    ((thd) view).setModel(qhdVar);
                    ((thd) view).B0.setOnFinalImageSetCallback(new k61(this, qhdVar, messageModel, 9));
                    break;
                }
                break;
            default:
                rz rzVar4 = messageModel.y0.d;
                qhd qhdVar2 = rzVar4 instanceof qhd ? (qhd) rzVar4 : null;
                if (qhdVar2 != null) {
                    uhd uhdVar = (uhd) this.M0;
                    uhdVar.setModel(qhdVar2);
                    uhdVar.H0.setOnFinalImageSetCallback(new k61(this, qhdVar2, messageModel, 10));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ao8
    public void N(dr0 dr0Var) {
        switch (this.X0) {
            case 1:
                ((h23) this.M0).w(dr0Var);
                break;
            case 3:
                ((uhd) this.M0).w(dr0Var);
                break;
        }
    }

    @Override // defpackage.ao8
    public final void P(j53 j53Var) {
        switch (this.X0) {
            case 0:
                b23 b23Var = (b23) this.M0;
                b23Var.setDateTextColor(j53Var.b.a);
                b23Var.A0.f();
                break;
            case 1:
                ((h23) this.M0).G0.f();
                break;
            case 2:
                ((thd) this.M0).setDateTextColor(j53Var.b.a);
                break;
            default:
                uhd uhdVar = (uhd) this.M0;
                if (!uhdVar.v()) {
                    uhdVar.getDate$message_list_release().setTextColor$message_list_release(j53Var.b.a);
                    break;
                }
                break;
        }
    }
}
