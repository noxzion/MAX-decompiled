package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public abstract class pn {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        up3 nfcVar;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                nfcVar = new nfc(clipData, 3);
            } else {
                vp3 vp3Var = new vp3();
                vp3Var.b = clipData;
                vp3Var.c = 3;
                nfcVar = vp3Var;
            }
            eaf.g(textView, nfcVar.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        up3 nfcVar;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            nfcVar = new nfc(clipData, 3);
        } else {
            vp3 vp3Var = new vp3();
            vp3Var.b = clipData;
            vp3Var.c = 3;
            nfcVar = vp3Var;
        }
        eaf.g(view, nfcVar.build());
        return true;
    }
}
