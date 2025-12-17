import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { environment } from '../../environment/environment';

@Injectable({
  providedIn: 'root'
})
export class CommentService {

  private readonly http = inject(HttpClient);

  getAllComment(productId: number) {
    return this.http.get(`${environment.api_url}/api/comment/${productId}/all`)
  }

   getAllAnswer(commentId: number) {
    return this.http.get(`${environment.api_url}/api/comment/${commentId}/answer/all`)
  }

  addComment(productId: number, data: any) {
    return this.http.post(`${environment.api_url}/api/comment/${productId}/add`, data)
  }

  likeComment(commetId: number) {
    return this.http.post(`${environment.api_url}/api/comment/like?commentId=${commetId}`, {})
  }

  dislikeComment(commetId: number) {
    return this.http.post(`${environment.api_url}/api/comment/dislike?commentId=${commetId}`, {})
  }

  likeAnswer(answerId: number) {
    return this.http.post(`${environment.api_url}/api/comment/answer/like?answerId=${answerId}`, {})
  }

  dislikeAnswer(answerId: number) {
    return this.http.post(`${environment.api_url}/api/comment/answer/dislike?answerId=${answerId}`, {})
  }

  addAnswerToComment(commentId: number, req: any) {
    return this.http.post(`${environment.api_url}/api/comment/${commentId}/answer`, req)
  }

  deleteComment(id: number) {
    return this.http.delete(`${environment.api_url}/api/comment/delete/${id}`)
  }

  deleteAnswer(id: number) {
    return this.http.delete(`${environment.api_url}/api/comment/delete/${id}/answer`)
  }

}
