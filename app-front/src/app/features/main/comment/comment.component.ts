import { DatePipe, NgClass } from '@angular/common';
import { Component, Input, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { CommentService } from '../../../core/service/comment-service';

@Component({
  selector: 'app-comment',
  imports: [DatePipe, ReactiveFormsModule, NgClass],
  templateUrl: './comment.component.html',
  styleUrl: './comment.component.scss'
})
export class CommentComponent implements OnInit {
  selfUserId: any;
  comments: any;
  commentForm !: FormGroup;
  answerForm !: FormGroup;
  answers: any;
  index: any;
  storeIndex: any[] = [];

  loadingAnswer !: boolean;
  loadingComment !: boolean;
  blockLoading !: boolean;

  @Input()
  productId !: number;

  constructor(
    private fb: FormBuilder,
    private commentService: CommentService
  ) { }

  ngOnInit(): void {
    this.commentForm = this.fb.group({
      content: [null, [Validators.required]]
    });

    this.answerForm = this.fb.group({
      content: [null, [Validators.required]]
    })

    this.selfUserId = localStorage.getItem('userId');
    this.selfUserId = parseInt(this.selfUserId);

    this.getAllComment(this.productId);

  }

  addComment() {
    this.blockLoading  =true;
    var content = this.commentForm.get('content')?.value;
    if (content?.trim()) {
      this.commentService.addComment(this.productId, this.commentForm.value).subscribe({
        next: (res) => {
          console.log(res);
          this.getAllComment(this.productId);
          this.commentForm.reset();
        }
      })
    }
  }

  getAllComment(productId: number) {
    if (!this.blockLoading) this.loadingComment = true;
    this.commentService.getAllComment(productId).subscribe({
      next: (res) => {
        this.comments = res
        this.loadingComment = false;
      },
      error : () => this.loadingComment = false
    })
  }

  onLikeComment(commentId: number) {
    this.blockLoading = true;
    this.commentService.likeComment(commentId).subscribe({
      next: () => {
        this.getAllComment(this.productId);
      }
    })
  }

  onDislikeComment(commentId: number) {
    this.blockLoading = true;
    this.commentService.dislikeComment(commentId).subscribe({
      next: () => {
        this.getAllComment(this.productId);
      }
    })
  }

  onDeleteComment(commentId: number) {
    this.blockLoading = true;
    this.commentService.deleteComment(commentId).subscribe({
      next: () => this.getAllComment(this.productId)
    })
  }

  //------------------------------ANSWER-------------------------------
  onAnswer(index: number, commentId: number) {
    this.index = index;
    this.storeIndex.push(index)
    
    if(this.storeIndex[0] != this.storeIndex[1]) this.getAllAnswer(commentId);
    if (this.storeIndex.length == 2) this.storeIndex.shift();
  }

  getAllAnswer(commentId: number) {
    if (!this.blockLoading) this.loadingAnswer = true;
    this.commentService.getAllAnswer(commentId).subscribe({
      next: (res) => {
        this.answers = res;
        this.loadingAnswer = false;
      }
    })
  }

  addAnswerToComment(commentId: number) {
    this.blockLoading = true;
    var content = this.answerForm.get('content')?.value;
    if (content?.trim()) {
      this.commentService.addAnswerToComment(commentId, { content }).subscribe({
        next: () => {
          this.getAllComment(this.productId);
          this.answerForm.reset();
          this.getAllAnswer(commentId);
        }, error : (err) => console.log(err)
      })
    }
  }

  onDislikeAnswer(answerId: number, commentId: number) {
    this.blockLoading = true;
    this.commentService.dislikeAnswer(answerId).subscribe({
      next: () => this.getAllAnswer(commentId)

    })
  }

  onLikeAnswer(answerId: number, commentId: number) {
    this.blockLoading = true;
    this.commentService.likeAnswer(answerId).subscribe({
      next: () => this.getAllAnswer(commentId)
    })
  }

  onDeleteAnswer(answerId: number, commentId: number) {
    this.blockLoading = true;
    this.commentService.deleteAnswer(answerId).subscribe({
      next: () => {
        this.getAllComment(this.productId);
        this.getAllAnswer(commentId);
      }
    })
  }
}
