package defpackage;

import android.content.Context;
import android.content.Intent;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.mediatypepicker.MediaTypePickerWidget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import ru.ok.messages.location.ActLocationMap;

/* loaded from: classes.dex */
public final class hh8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaTypePickerWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh8(Continuation continuation, MediaTypePickerWidget mediaTypePickerWidget) {
        super(2, continuation);
        this.Y = mediaTypePickerWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hh8 hh8Var = (hh8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hh8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hh8 hh8Var = new hh8(continuation, this.Y);
        hh8Var.X = obj;
        return hh8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean zF = hhd.f(sg9Var, og8.b);
        MediaTypePickerWidget mediaTypePickerWidget = this.Y;
        if (zF) {
            k77[] k77VarArr = MediaTypePickerWidget.Y;
            Context context = mediaTypePickerWidget.getContext();
            k77 k77Var = MediaTypePickerWidget.Y[0];
            long jLongValue = ((Number) mediaTypePickerWidget.a.a(mediaTypePickerWidget)).longValue();
            int i = ActLocationMap.Y0;
            Intent intent = new Intent(context, (Class<?>) ActLocationMap.class);
            intent.putExtra("ru.ok.tamtam.extra.CHAT_ID", jLongValue);
            intent.putExtra("map:DISABLE_LIVE", false);
            intent.putExtra("map:REGULAR_SENDING", true);
            mediaTypePickerWidget.startActivityForResult(intent, 371);
        } else if (hhd.f(sg9Var, pg8.b)) {
            k77[] k77VarArr2 = MediaTypePickerWidget.Y;
            mediaTypePickerWidget.getClass();
            k77[] k77VarArr3 = BottomSheetWidget.B0;
            jc3 jc3VarC = rf0.c(k2a.H, 6, null);
            jc3VarC.a(new kc3(1, new hge(k2a.G), 3, false));
            jc3VarC.a(new kc3(2, new hge(k2a.F), 3, false));
            jc3VarC.a(new kc3(3, new hge(k2a.E), 1, false));
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
            confirmationBottomSheetE.setTargetController(mediaTypePickerWidget);
            rr3 parentController = mediaTypePickerWidget;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(mediaTypePickerWidget);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else if (sg9Var instanceof a34) {
            ul2.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
