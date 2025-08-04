package defpackage;

import android.view.View;
import android.view.ViewGroup;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class naf extends icc implements i26 {
    public final /* synthetic */ View X;
    public int c;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public naf(View view, Continuation continuation) {
        super(2, continuation);
        this.X = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((naf) n((gyc) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        naf nafVar = new naf(this.X, continuation);
        nafVar.o = obj;
        return nafVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object obj2;
        Object obj3 = pu3.a;
        int i = this.c;
        View view = this.X;
        if (i == 0) {
            wx3.H(obj);
            gyc gycVar = (gyc) this.o;
            this.o = gycVar;
            this.c = 1;
            gycVar.b(view, this);
            return obj3;
        }
        Object obj4 = jue.a;
        if (i == 1) {
            gyc gycVar2 = (gyc) this.o;
            wx3.H(obj);
            if (view instanceof ViewGroup) {
                this.o = null;
                this.c = 2;
                gycVar2.getClass();
                uqe uqeVar = new uqe(new u1(4, (ViewGroup) view));
                if (uqeVar.b.hasNext()) {
                    gycVar2.c = uqeVar;
                    gycVar2.a = 2;
                    gycVar2.o = this;
                    obj2 = obj3;
                } else {
                    obj2 = obj4;
                }
                if (obj2 != obj3) {
                    obj2 = obj4;
                }
                if (obj2 == obj3) {
                    return obj3;
                }
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj4;
    }
}
