package defpackage;

import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import one.me.profile.screens.avatars.ContactAvatarWidget;
import one.me.profile.screens.avatars.ContactAvatarsScreen;

/* loaded from: classes2.dex */
public final class g33 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ int a;
    public final Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g33(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public boolean a(MotionEvent motionEvent) {
        ao8 ao8Var = (ao8) this.c;
        View view = ao8Var.M0;
        if (!(view instanceof zq8) || view.getTouchDelegate() == null) {
            return false;
        }
        return ao8Var.M0.getTouchDelegate().onTouchEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                if (!a(motionEvent)) {
                    KeyEvent.Callback callback = ((ao8) this.c).M0;
                    ho8 ho8Var = callback instanceof ho8 ? (ho8) callback : null;
                    if (ho8Var != null) {
                        ho8Var.d(motionEvent, ao8.V0);
                    }
                }
                return true;
            case 3:
                return true;
            case 4:
                return true;
            case 5:
                ubd ubdVar = (ubd) this.b;
                TouchDelegate touchDelegate = ubdVar.getTouchDelegate();
                if (!(touchDelegate != null ? touchDelegate.onTouchEvent(motionEvent) : false) && ubdVar.z0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    ubdVar.getRippleDrawable().setHotspot(motionEvent.getX(), motionEvent.getY());
                    ubdVar.getBorderDrawable().setHotspot(motionEvent.getX(), motionEvent.getY());
                    ubdVar.setPressed(true);
                    ubdVar.invalidate();
                }
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                if (!a(motionEvent)) {
                    ((sn8) ((ao8) this.c).a).performLongClick();
                    break;
                }
                break;
            case 3:
                super.onLongPress(motionEvent);
                ((s16) this.c).invoke();
                break;
            case 4:
            default:
                super.onLongPress(motionEvent);
                break;
            case 5:
                ubd ubdVar = (ubd) this.b;
                TouchDelegate touchDelegate = ubdVar.getTouchDelegate();
                if (!(touchDelegate != null ? touchDelegate.onTouchEvent(motionEvent) : false)) {
                    ubdVar.setPressed(false);
                    ubdVar.invalidate();
                    ubdVar.performLongClick();
                    break;
                }
                break;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                dg3 dg3Var = (dg3) this.b;
                if (dg3Var != null) {
                    k77[] k77VarArr = ContactAvatarWidget.X;
                    ContactAvatarWidget contactAvatarWidget = (ContactAvatarWidget) this.c;
                    contactAvatarWidget.getClass();
                    k77 k77Var = ContactAvatarWidget.X[0];
                    ((Number) contactAvatarWidget.b.a(contactAvatarWidget)).longValue();
                    ContactAvatarsScreen contactAvatarsScreen = (ContactAvatarsScreen) dg3Var;
                    contactAvatarsScreen.w0(!(contactAvatarsScreen.y0().getVisibility() == 0));
                }
                return true;
            default:
                return super.onSingleTapConfirmed(motionEvent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSingleTapUp(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g33.onSingleTapUp(android.view.MotionEvent):boolean");
    }

    public g33(ao8 ao8Var, yn8 yn8Var) {
        this.a = 2;
        this.c = ao8Var;
        this.b = yn8Var;
    }
}
