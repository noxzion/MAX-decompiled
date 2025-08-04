package defpackage;

import android.view.View;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class eb1 implements View.OnLongClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eb1(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = CallLinkInfoScreen.F0;
                if (((za1) obj2).d instanceof xa1) {
                    jb1 jb1VarM0 = ((CallLinkInfoScreen) obj).m0();
                    CharSequence charSequence = ((za1) jb1VarM0.w0.a.getValue()).c;
                    if (charSequence != null) {
                        taf.o(jb1VarM0.x0, new p81(charSequence));
                        break;
                    }
                }
                break;
            case 1:
                ((u16) obj2).invoke((ph8) obj);
                break;
            case 2:
                ((i26) obj2).invoke(Long.valueOf(((lk3) obj).a), view);
                break;
            case 3:
                ktd ktdVar = ((hr7) obj2).L0;
                if (ktdVar != null) {
                    ((htd) obj).m(ktdVar);
                    break;
                }
                break;
            case 4:
                ((i26) obj2).invoke(Long.valueOf(((ei8) obj).a), view);
                break;
            case 5:
                ao8 ao8Var = (ao8) obj;
                long j = ao8Var.N0;
                k77[] k77VarArr2 = MessagesListWidget.b1;
                ((k09) ((qn8) obj2)).a.v0(j, ao8Var.M0);
                break;
            case 6:
                zta ztaVar = ((ira) obj).w0;
                break;
            case 7:
                ktd ktdVar2 = ((hr7) obj2).L0;
                if (ktdVar2 != null) {
                    ((htd) obj).m(ktdVar2);
                    break;
                }
                break;
            case 8:
                dtc dtcVar = ((dud) obj2).N0;
                if (dtcVar != null) {
                    ((u16) obj).invoke(dtcVar);
                    break;
                }
                break;
            default:
                ktd ktdVar3 = ((hr7) obj2).L0;
                if (ktdVar3 != null) {
                    ((htd) obj).m(ktdVar3);
                    break;
                }
                break;
        }
        return true;
    }
}
