//点赞功能
function sendLikeReq(tweetId) {
    // 这里可以添加 AJAX 请求代码，发送点赞请求到服务器端
    axios.post("/tproject/tweet/like?tweet_id="+ tweetId).then(function (response) {
        let likeCount = response.data;
        document.getElementById("likesCount_"+tweetId).innerText = likeCount;
    })
}

//日期格式化
function formatDate(dateStr) {
    if (!dateStr) return '';
    const date = new Date(dateStr);
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    const hours = String(date.getHours()).padStart(2, '0');
    const minutes = String(date.getMinutes()).padStart(2, '0');
    return `${year}-${month}-${day} ${hours}:${minutes}`;
}

// 评论功能
function toggleComments(tweetId) {
    const commentsSection = document.getElementById('commentsSection_' + tweetId);
    const commentInputSection = document.getElementById('commentInputSection_' + tweetId);

    if (commentsSection.classList.contains('hidden')) {
        // 展开评论列表和评论框
        commentsSection.classList.remove('hidden');
        commentInputSection.classList.remove('hidden');
        // 加载评论数据并渲染到页面上
        getAndRenderComments(tweetId)
    } else {
        // 折叠评论列表和评论框
        commentsSection.classList.add('hidden');
        commentInputSection.classList.add('hidden');
    }
}

function getAndRenderComments(tweetId){
    //发请求之前清空评论区
    document.getElementById("commentsList_" + tweetId).innerHTML = "";
    axios.get("/tproject/comment/list?tweet_id="+tweetId)
        .then(function (response){
            let respData = response.data;
            let commentArr = respData.data;
            //更新评论数量

            //实现
            if (commentArr && commentArr.length > 0) {
                for (const ele of commentArr) {
                    let htmlStr = `<div class="flex space-x-3 comment-item">
                                            <div class="w-10 h-10 bg-gradient-to-r from-green-500 to-teal-500 rounded-full flex-shrink-0"></div>
                                            <div class="flex-1">
                                                <div class="flex items-center space-x-2">
                                                    <span class="font-bold">${ele.userId}</span>
                                                    <span class="text-gray-500 text-sm">${formatDate(ele.createdAt)}</span>
                                                </div>
                                                <p class="text-gray-800 mt-1">${ele.content}</p>
                                                <div class="flex items-center space-x-4 mt-2 text-gray-500 text-sm">
                                                    <button class="hover:text-blue-500 transition-colors">
                                                        <i class="far fa-comment"></i> 回复
                                                    </button>
                                                    <button class="hover:text-red-500 transition-colors">
                                                        <i class="far fa-heart"></i> 12
                                                    </button>
                                                </div>
                                            </div>
                                        </div>`;

                    document.getElementById("commentsList_" + tweetId).innerHTML += htmlStr;
                }
            }
        })
}

function loadComments(tweetId) {
    axios.get('/tproject/comment/list?tweet_id=' + tweetId).then(function(response) {
        const comments = response.data;
        const commentsList = document.getElementById('commentsList_' + tweetId);
        commentsList.innerHTML = '';

        if (comments.length === 0) {
            commentsList.innerHTML = '<p class="text-gray-500 text-center py-4">暂无评论</p>';
            return;
        }

        comments.forEach(function(comment) {
            const commentDiv = document.createElement('div');
            commentDiv.className = 'flex space-x-3 comment-item';

            const avatarDiv = document.createElement('div');
            avatarDiv.className = 'w-10 h-10 bg-gradient-to-r from-green-500 to-teal-500 rounded-full flex-shrink-0';

            const contentDiv = document.createElement('div');
            contentDiv.className = 'flex-1';

            const headerDiv = document.createElement('div');
            headerDiv.className = 'flex items-center space-x-2';

            const usernameSpan = document.createElement('span');
            usernameSpan.className = 'font-bold';
            usernameSpan.textContent = comment.username;

            const dateSpan = document.createElement('span');
            dateSpan.className = 'text-gray-500 text-sm';
            dateSpan.textContent = comment.createdAt;

            headerDiv.appendChild(usernameSpan);
            headerDiv.appendChild(dateSpan);

            const textP = document.createElement('p');
            textP.className = 'text-gray-800 mt-1';
            textP.textContent = comment.content;

            const actionsDiv = document.createElement('div');
            actionsDiv.className = 'flex items-center space-x-4 mt-2 text-gray-500 text-sm';

            const replyBtn = document.createElement('button');
            replyBtn.className = 'hover:text-blue-500 transition-colors';
            replyBtn.innerHTML = '<i class="far fa-comment"></i> 回复';
            replyBtn.onclick = function() { showReply(tweetId, comment.id); };

            const likeBtn = document.createElement('button');
            likeBtn.className = 'hover:text-red-500 transition-colors';
            likeBtn.innerHTML = '<i class="far fa-heart"></i> ' + (comment.likesCount || 0);

            actionsDiv.appendChild(replyBtn);
            actionsDiv.appendChild(likeBtn);

            contentDiv.appendChild(headerDiv);
            contentDiv.appendChild(textP);
            contentDiv.appendChild(actionsDiv);

            commentDiv.appendChild(avatarDiv);
            commentDiv.appendChild(contentDiv);

            commentsList.appendChild(commentDiv);
        });
    }).catch(function(error) {
        console.error('加载评论失败:', error);
    });
}

function showReply(tweetId, commentId) {
    const commentInputSection = document.getElementById('commentInputSection_' + tweetId);
    const replyInput = document.getElementById('commentInput_' + tweetId);

    // 确保评论框显示
    commentInputSection.classList.remove('hidden');

    // 设置回复ID
    document.getElementById('replyToCommentId_' + tweetId).value = commentId;

    // 更新placeholder
    replyInput.placeholder = '回复评论...';
    replyInput.focus();

    // 滚动到评论框
    commentInputSection.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
}

function submitComment(tweetId) {
    const commentInput = document.getElementById('commentInput_' + tweetId);
    const content = commentInput.value.trim();

    if (!content) {
        alert('请输入评论内容');
        return;
    }

    axios.post(`/tproject/comment/post?tweet_id=${tweetId}&content=${content}`).then(function(response) {
        let respData = response.data;
        if (respData.code == 0) {
            getAndRenderComments(tweetId);
        } else {
            alert(response.data.message || '评论失败');
        }
    });
}

// 图片功能
const imageInput = document.getElementById('imageInput');
const imagePreviewContainer = document.getElementById('imagePreviewContainer');
const tweetForm = document.getElementById('tweetForm');
let selectedFiles = [];
let previewUrls = [];

imageInput.addEventListener('change', function(e) {
    const files = Array.from(e.target.files);
    const remainingSlots = 9 - selectedFiles.length;

    if (files.length > remainingSlots) {
        alert('最多只能选择9张图片');
        imageInput.value = '';
        return;
    }

    files.forEach(file => {
        if (file.type.startsWith('image/')) {
            selectedFiles.push(file);
            // 创建 Blob URL 用于预览
            const url = URL.createObjectURL(file);
            previewUrls.push(url);}});

    renderImagePreviews();
    imageInput.value = '';
});

function renderImagePreviews() {
    imagePreviewContainer.innerHTML = '';

    if (selectedFiles.length === 0) {
        // 清理所有 Blob URL
        previewUrls.forEach(url => URL.revokeObjectURL(url));
        previewUrls = [];
        imagePreviewContainer.classList.add('hidden');
        return;
    }

    imagePreviewContainer.classList.remove('hidden');

    // 根据图片数量设置 grid 列数
    if (selectedFiles.length === 1) {
        imagePreviewContainer.classList.remove('image-preview-grid');
        imagePreviewContainer.style.display = 'grid';
        imagePreviewContainer.style.gridTemplateColumns = '1fr';
    } else if (selectedFiles.length === 2) {
        imagePreviewContainer.classList.remove('image-preview-grid');
        imagePreviewContainer.style.display = 'grid';
        imagePreviewContainer.style.gridTemplateColumns = 'repeat(2, 1fr)';
    } else if (selectedFiles.length === 3) {
        imagePreviewContainer.classList.remove('image-preview-grid');
        imagePreviewContainer.style.display = 'grid';
        imagePreviewContainer.style.gridTemplateColumns = 'repeat(3, 1fr)';
    } else {
        imagePreviewContainer.classList.add('image-preview-grid');
        imagePreviewContainer.style.gridTemplateColumns = '';
    }

    // 使用 DOM API 创建元素，避免 innerHTML 注入 Blob URL 被浏览器安全策略拦截
    selectedFiles.forEach((file, index) => {
        const div = document.createElement('div');
        div.className = 'image-preview-item';

        if (selectedFiles.length === 1) {
            div.style.gridColumn = 'span 1';
            div.style.maxHeight = '300px';
        } else if (selectedFiles.length === 2) {
            div.classList.add('double');
        } else if (selectedFiles.length === 4) {
            div.style.gridColumn = 'span 1';
        }

        // 用 createElement 创建 img，直接赋值 src，不经过 innerHTML 解析
        const img = document.createElement('img');
        img.src = previewUrls[index];
        img.alt = '预览图片';

        // 用 createElement 创建删除按钮
        const removeBtn = document.createElement('div');
        removeBtn.className = 'remove-btn';
        removeBtn.onclick = () => removeImage(index);

        const icon = document.createElement('i');
        icon.className = 'fas fa-times text-white text-sm';
        removeBtn.appendChild(icon);

        div.appendChild(img);
        div.appendChild(removeBtn);
        imagePreviewContainer.appendChild(div);
    });
}

function removeImage(index) {
    // 释放 Blob URL
    if (previewUrls[index]) {
        URL.revokeObjectURL(previewUrls[index]);
    }
    selectedFiles.splice(index, 1);
    previewUrls.splice(index, 1);
    renderImagePreviews();
}

// 改为普通表单提交：将 selectedFiles 同步写入隐藏 input 后直接 submit
tweetForm.addEventListener('submit', function(e) {
    e.preventDefault();

    const content = document.getElementById('tweetContent').value.trim();

    if (!content && selectedFiles.length === 0) {
        alert('请输入内容或选择图片');
        return;
    }

    // 用 DataTransfer 把selectedFiles 写回 imageInput.files，再正常提交
    const dt = new DataTransfer();
    selectedFiles.forEach(file => dt.items.add(file));
    imageInput.files = dt.files;

    // 直接触发原生表单提交，浏览器会携带 session cookie，Servlet 能正常读到session
    tweetForm.submit();
});