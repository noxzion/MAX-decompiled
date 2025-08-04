package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final /* synthetic */ class go3 implements e8 {
    @Override // defpackage.e8
    public final void a(sgc sgcVar) {
        Intent intent = new Intent("android.intent.action.INSERT");
        intent.setType("vnd.android.cursor.dir/raw_contact");
        intent.putExtra("finishActivityOnSaveCompleted", true);
        try {
            jjd.C(sgcVar).startActivityForResult(intent, HttpStatus.SC_PROCESSING);
        } catch (ActivityNotFoundException unused) {
            udd.s("ContactsDeepLinkFactory", "createContact: failed, no activity found", null);
        }
    }
}
