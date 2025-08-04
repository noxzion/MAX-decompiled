package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ak7 extends jk7 implements wie {
    public static final String[] d = {"_id", "_data"};
    public static final String[] e = {"_data"};
    public static final Rect f = new Rect(0, 0, 512, 384);
    public static final Rect g = new Rect(0, 0, 96, 96);
    public final ContentResolver c;

    public ak7(Executor executor, qe4 qe4Var, ContentResolver contentResolver) {
        super(executor, qe4Var);
        this.c = contentResolver;
    }

    @Override // defpackage.wie
    public final boolean b(hbc hbcVar) {
        Rect rect = f;
        return vx3.A(rect.width(), rect.height(), hbcVar);
    }

    @Override // defpackage.jk7
    public final ax4 d(tr6 tr6Var) {
        hbc hbcVar;
        ax4 ax4VarF;
        int iQ;
        Uri uri = tr6Var.b;
        if (!fye.d(uri) || (hbcVar = tr6Var.i) == null) {
            return null;
        }
        Cursor cursorQuery = this.c.query(uri, d, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst() || (ax4VarF = f(hbcVar, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")))) == null) {
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("_data");
            if (columnIndex >= 0) {
                String string = cursorQuery.getString(columnIndex);
                if (string != null) {
                    try {
                        iQ = d8.q(new ExifInterface(string).getAttributeInt("Orientation", 1));
                    } catch (IOException e2) {
                        if (m75.a.i(6)) {
                            m75.a.e(ak7.class.getSimpleName(), "Unable to retrieve thumbnail rotation for ".concat(string), e2);
                        }
                    }
                    ax4VarF.o = iQ;
                } else {
                    iQ = 0;
                    ax4VarF.o = iQ;
                }
            }
            return ax4VarF;
        } finally {
            cursorQuery.close();
        }
    }

    @Override // defpackage.jk7
    public final String e() {
        return "LocalContentUriThumbnailFetchProducer";
    }

    public final ax4 f(hbc hbcVar, long j) {
        int i;
        int columnIndex;
        Rect rect = g;
        if (vx3.A(rect.width(), rect.height(), hbcVar)) {
            i = 3;
        } else {
            Rect rect2 = f;
            i = vx3.A(rect2.width(), rect2.height(), hbcVar) ? 1 : 0;
        }
        if (i == 0) {
            return null;
        }
        Cursor cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.c, j, i, e);
        if (cursorQueryMiniThumbnail == null) {
            return null;
        }
        try {
            if (cursorQueryMiniThumbnail.moveToFirst() && (columnIndex = cursorQueryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                String string = cursorQueryMiniThumbnail.getString(columnIndex);
                string.getClass();
                if (new File(string).exists()) {
                    return c(new FileInputStream(string), (int) new File(string).length());
                }
            }
            return null;
        } finally {
            cursorQueryMiniThumbnail.close();
        }
    }
}
