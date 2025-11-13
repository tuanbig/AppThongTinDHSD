package com.library.bookapp.helper;

import android.content.Context;
import android.net.Uri;

import java.io.File;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;

public class FileUploadHelper {

    public static MultipartBody.Part prepareFilePart(Context context, Uri fileUri) {
        File file = FileUtils.getFile(context, fileUri);
        RequestBody requestFile = RequestBody.create(MultipartBody.FORM, file);
        return MultipartBody.Part.createFormData("file", "image.png", requestFile);
    }
}
