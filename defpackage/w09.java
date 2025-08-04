package defpackage;

import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.pinbars.PinBarsWidget;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class w09 implements pj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pj5 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w09(pj5 pj5Var, Object obj, int i) {
        this.a = i;
        this.b = pj5Var;
        this.c = obj;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objC = this.b.c(new ac(rj5Var, 29, (MessagesListWidget) this.c), continuation);
                if (objC != pu3.a) {
                    break;
                }
                break;
            case 1:
                Object objC2 = this.b.c(new of9(rj5Var, 0, (lqc) this.c), continuation);
                if (objC2 != pu3.a) {
                    break;
                }
                break;
            case 2:
                Object objC3 = this.b.c(new of9(rj5Var, 1, (xra) this.c), continuation);
                if (objC3 != pu3.a) {
                    break;
                }
                break;
            case 3:
                Object objC4 = this.b.c(new of9(rj5Var, 2, (lsa) this.c), continuation);
                if (objC4 != pu3.a) {
                    break;
                }
                break;
            case 4:
                Object objC5 = this.b.c(new of9(rj5Var, 3, (wta) this.c), continuation);
                if (objC5 != pu3.a) {
                    break;
                }
                break;
            case 5:
                Object objC6 = this.b.c(new of9(rj5Var, 4, (kua) this.c), continuation);
                if (objC6 != pu3.a) {
                    break;
                }
                break;
            case 6:
                Object objC7 = this.b.c(new of9(rj5Var, 5, (PinBarsWidget) this.c), continuation);
                if (objC7 != pu3.a) {
                    break;
                }
                break;
            case 7:
                Object objC8 = this.b.c(new of9(rj5Var, 6, (q7b) this.c), continuation);
                if (objC8 != pu3.a) {
                    break;
                }
                break;
            case 8:
                Object objC9 = this.b.c(new of9(rj5Var, 8, (wed) this.c), continuation);
                if (objC9 != pu3.a) {
                    break;
                }
                break;
            case 9:
                Object objC10 = this.b.c(new of9(rj5Var, 9, (fkd) this.c), continuation);
                if (objC10 != pu3.a) {
                    break;
                }
                break;
            case 10:
                Object objC11 = this.b.c(new of9(rj5Var, 11, (lwd) this.c), continuation);
                if (objC11 != pu3.a) {
                    break;
                }
                break;
            case 11:
                Object objC12 = this.b.c(new of9(rj5Var, 12, (kyd) this.c), continuation);
                if (objC12 != pu3.a) {
                    break;
                }
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                Object objC13 = this.b.c(new of9(rj5Var, 13, (wve) this.c), continuation);
                if (objC13 != pu3.a) {
                    break;
                }
                break;
            default:
                Object objC14 = this.b.c(new of9(rj5Var, 14, (yge) this.c), continuation);
                if (objC14 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
