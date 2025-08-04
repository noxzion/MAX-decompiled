package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.contacts.ContactsPickerScreen;

/* loaded from: classes.dex */
public final class to3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ContactsPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to3(Continuation continuation, ContactsPickerScreen contactsPickerScreen) {
        super(2, continuation);
        this.Y = contactsPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        to3 to3Var = (to3) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        to3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        to3 to3Var = new to3(continuation, this.Y);
        to3Var.X = obj;
        return to3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objPrevious;
        wx3.H(obj);
        ro3 ro3Var = (ro3) this.X;
        if (!(ro3Var instanceof ro3)) {
            throw new NoWhenBranchMatchedException();
        }
        mm3 mm3Var = ro3Var.a;
        k77[] k77VarArr = ContactsPickerScreen.z0;
        ContactsPickerScreen contactsPickerScreen = this.Y;
        ArrayList arrayListE = contactsPickerScreen.getRouter().e();
        ListIterator listIterator = arrayListE.listIterator(arrayListE.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((vgc) objPrevious).a instanceof gy5) {
                break;
            }
        }
        vgc vgcVar = (vgc) objPrevious;
        Object obj2 = vgcVar != null ? vgcVar.a : null;
        gy5 gy5Var = obj2 instanceof gy5 ? (gy5) obj2 : null;
        if (gy5Var != null) {
            k77[] k77VarArr2 = ContactsPickerScreen.z0;
            k77 k77Var = k77VarArr2[0];
            jr jrVar = contactsPickerScreen.x0;
            if (((Number) jrVar.a(contactsPickerScreen)).intValue() != 0) {
                Intent intent = new Intent();
                intent.putExtra("contacts.picker.result.key", mm3Var);
                k77 k77Var2 = k77VarArr2[0];
                gy5Var.Q(((Number) jrVar.a(contactsPickerScreen)).intValue(), -1, intent);
                ex9 onBackPressedDispatcher = contactsPickerScreen.getOnBackPressedDispatcher();
                if (onBackPressedDispatcher != null) {
                    onBackPressedDispatcher.d();
                }
                bm3.p(contactsPickerScreen);
            }
        }
        return jue.a;
    }
}
