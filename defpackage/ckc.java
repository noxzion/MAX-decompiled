package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.messages.views.dialogs.SaveToGalleryDialog;

/* loaded from: classes2.dex */
public final class ckc extends l5e implements i26 {
    public int X;
    public final /* synthetic */ SaveToGalleryDialog Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckc(SaveToGalleryDialog saveToGalleryDialog, String str, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = saveToGalleryDialog;
        this.Z = str;
        this.w0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ckc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ckc(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        SaveToGalleryDialog saveToGalleryDialog = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ikc ikcVar = new ikc((knc) ((o2a) (saveToGalleryDialog.c0() != null ? vl.b() : vl.b())).getAccessor().c(knc.class), ((n3a) ((pae) ((o2a) ((k93) saveToGalleryDialog.I1.b)).getAccessor().c(pae.class))).b(), (cla) ((o2a) (saveToGalleryDialog.c0() != null ? vl.b() : vl.b())).getAccessor().c(cla.class));
            this.X = 1;
            obj = ikcVar.b(this.Z, this.w0, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        saveToGalleryDialog.p1(((Boolean) obj).booleanValue());
        return jue.a;
    }
}
