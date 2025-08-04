package defpackage;

import android.text.Layout;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class wd1 implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wd1(dud dudVar, u16 u16Var) {
        this.a = 4;
        this.c = dudVar;
        this.b = u16Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        u16 u16Var;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = CallOpponentsListWidget.L0;
                if (view instanceof EditText) {
                    EditText editText = (EditText) view;
                    if (motionEvent.getX() >= editText.getWidth() - editText.getTotalPaddingRight()) {
                        if (motionEvent.getAction() == 1) {
                            ((u16) obj).invoke((EditText) obj2);
                            break;
                        }
                    }
                }
                break;
            case 1:
                i55 i55Var = (i55) obj;
                SpannableString text = i55Var.getText();
                if (text != null) {
                    yz2 yz2Var = ((an3) obj2).b;
                    Layout textLayout = i55Var.getTextLayout();
                    yz2Var.getClass();
                    if (motionEvent.getAction() == 0) {
                        yz2Var.d = new afc(new WeakReference(view), textLayout);
                        yz2Var.e = text;
                    }
                    break;
                }
                break;
            case 2:
                k77[] k77VarArr2 = MessageWriteWidget.J0;
                ((u16) obj).invoke(motionEvent);
                break;
            case 3:
                if (motionEvent.getAction() == 1) {
                    Chip chip = (Chip) obj;
                    if (motionEvent.getX() <= chip.getChipStartPadding() + (chip.getChipIcon() != null ? r5.getIntrinsicWidth() : 0)) {
                        ((s16) obj2).invoke();
                        break;
                    }
                }
                break;
            default:
                dud dudVar = (dud) obj2;
                dtc dtcVar = dudVar.N0;
                btc btcVar = dtcVar instanceof btc ? (btc) dtcVar : null;
                if (motionEvent.getAction() == 0 && btcVar != null && btcVar.Y && (u16Var = (u16) obj) != null) {
                    u16Var.invoke(dudVar);
                    break;
                }
                break;
        }
        return false;
    }

    public /* synthetic */ wd1(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
