package defpackage;

import java.util.Collections;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.folders.edit.FolderEditScreen;

/* loaded from: classes.dex */
public final class zp5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ FolderEditScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp5(FolderEditScreen folderEditScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = folderEditScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zp5) n((up5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zp5 zp5Var = new zp5(this.Y, continuation);
        zp5Var.X = obj;
        return zp5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        tt6 tt6Var;
        wx3.H(obj);
        up5 up5Var = (up5) this.X;
        boolean z = up5Var instanceof rp5;
        jue jueVar = jue.a;
        FolderEditScreen folderEditScreen = this.Y;
        if (z) {
            k77[] k77VarArr = FolderEditScreen.w0;
            folderEditScreen.n0();
            folderEditScreen.getRouter().C();
            if (((rp5) up5Var).a && (tt6Var = (tt6) as5.a.getAccessor().e()) != null) {
                tt6Var.f(Collections.singleton(new st6(qt6.c, 1)), mnc.SETTINGS_FOLDERS);
            }
        } else if (up5Var instanceof tp5) {
            String str = ((vgc) o23.e0(folderEditScreen.getRouter().e())).b;
            if (str == null) {
                return jueVar;
            }
            folderEditScreen.n0();
            er5.c.P1().b(me4.j(":settings/folder/members-picker?tag=", str, "&members_ids=", o23.c0(((tp5) up5Var).a, ",", null, null, null, 62)), null);
        } else {
            if (!(up5Var instanceof sp5)) {
                throw new NoWhenBranchMatchedException();
            }
            k77[] k77VarArr2 = FolderEditScreen.w0;
            jjd.P(String.valueOf(((dq5) folderEditScreen.m0().y0.a.getValue()).a()), folderEditScreen);
        }
        return jueVar;
    }
}
