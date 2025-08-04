package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class qu8 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MessageWriteWidget b;

    public /* synthetic */ qu8(MessageWriteWidget messageWriteWidget, int i) {
        this.a = i;
        this.b = messageWriteWidget;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        CharSequence charSequenceSubSequence;
        int i = 2;
        int i2 = 6;
        MessageWriteWidget messageWriteWidget = this.b;
        jue jueVar = jue.a;
        int i3 = 1;
        switch (this.a) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                k77[] k77VarArr = MessageWriteWidget.J0;
                if (charSequence != null) {
                    int length = charSequence.length() - 1;
                    int i4 = 0;
                    boolean z = false;
                    while (i4 <= length) {
                        boolean z2 = hhd.o(charSequence.charAt(!z ? i4 : length), 32) <= 0;
                        if (z) {
                            if (z2) {
                                length--;
                            } else {
                                charSequenceSubSequence = charSequence.subSequence(i4, length + 1);
                            }
                        } else if (z2) {
                            i4++;
                        } else {
                            z = true;
                        }
                    }
                    charSequenceSubSequence = charSequence.subSequence(i4, length + 1);
                } else {
                    charSequenceSubSequence = null;
                }
                if ((((charSequenceSubSequence == null || charSequenceSubSequence.length() == 0) ? 1 : 0) ^ 1) != 0 && charSequence != null && h0e.d0(charSequence) == '\n') {
                    messageWriteWidget.z0();
                    break;
                }
                break;
            case 1:
                k77[] k77VarArr2 = MessageWriteWidget.J0;
                tu7 tu7Var = new tu7((EditText) obj, new c9(16, messageWriteWidget));
                messageWriteWidget.E0 = tu7Var;
                break;
            case 2:
                LinearLayout linearLayout = (LinearLayout) obj;
                k77[] k77VarArr3 = MessageWriteWidget.J0;
                qu8 qu8Var = new qu8(messageWriteWidget, 5);
                FrameLayout frameLayout = new FrameLayout(linearLayout.getContext());
                frameLayout.setId(y9a.w);
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                qu8Var.invoke(frameLayout);
                linearLayout.addView(frameLayout);
                break;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                k77[] k77VarArr4 = MessageWriteWidget.J0;
                if (zBooleanValue) {
                    nu8.z(messageWriteWidget.u0(), 2, 2);
                    break;
                }
                break;
            case 4:
                k77[] k77VarArr5 = MessageWriteWidget.J0;
                nu8 nu8VarU0 = messageWriteWidget.u0();
                nu8VarU0.getClass();
                taf.o(nu8VarU0.D0, new xt8((Uri) obj));
                break;
            default:
                ViewGroup viewGroup = (ViewGroup) obj;
                k77[] k77VarArr6 = MessageWriteWidget.J0;
                jq8 jq8Var = new jq8(viewGroup.getContext());
                Context context = jq8Var.getContext();
                MessageWriteWidget messageWriteWidget2 = this.b;
                GestureDetector gestureDetector = new GestureDetector(context, new h76(1, new tu8(0, 0, nu8.class, messageWriteWidget2.u0(), "onEmojiClick", "onEmojiClick(ZZ)V")));
                gestureDetector.setIsLongpressEnabled(false);
                jq8Var.setLeftInnerIconTouchListener(new cg3(gestureDetector, i2));
                jq8Var.setRightInnerIconVisible(true);
                GestureDetector gestureDetector2 = new GestureDetector(jq8Var.getContext(), new h76(1, new e78(0, messageWriteWidget2, MessageWriteWidget.class, "onClickAttachPicker", "onClickAttachPicker()V", 0, 1)));
                gestureDetector2.setIsLongpressEnabled(false);
                jq8Var.setRightInnerIconTouchListener(new cg3(gestureDetector2, i2));
                jq8Var.setRightOuterIconTouchListener(new wd1(new h87(1, messageWriteWidget2, MessageWriteWidget.class, "onTouch", "onTouch(Landroid/view/MotionEvent;)V", 0, 5), i, new GestureDetector(jq8Var.getContext(), new g33(new e78(0, messageWriteWidget2, MessageWriteWidget.class, "onRightOuterIconClick", "onRightOuterIconClick()V", 0, 2), 3, new e78(0, messageWriteWidget2, MessageWriteWidget.class, "onSendLongClick", "onSendLongClick()V", 0, 3)))));
                jq8Var.setVideoMessageEnabled(((kb5) ((jb5) messageWriteWidget2.Z.getValue())).u());
                jq8Var.setVideoMessageTouchListener(new jg1(3, messageWriteWidget2));
                if (((Boolean) messageWriteWidget2.x0.getValue()).booleanValue()) {
                    jq8Var.c.addTextChangedListener(new ae1(new qu8(messageWriteWidget2, i), 7, jq8Var));
                }
                jq8Var.setInputKeyListener(new ru8(i, messageWriteWidget2));
                jq8Var.setCustomSelectionActionModeCallback(new qu8(messageWriteWidget2, i3));
                viewGroup.addView(jq8Var);
                View az1Var = new az1(viewGroup.getContext());
                az1Var.setId(y9a.x);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 80;
                az1Var.setLayoutParams(layoutParams);
                az1Var.setBackgroundColor(0);
                viewGroup.addView(az1Var);
                break;
        }
        return jueVar;
    }
}
